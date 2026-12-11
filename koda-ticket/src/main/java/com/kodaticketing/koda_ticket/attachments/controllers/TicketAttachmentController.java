package com.kodaticketing.koda_ticket.attachments.controllers;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

import org.springframework.context.annotation.Profile;
import org.springframework.core.io.Resource;
import org.springframework.http.CacheControl;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.util.UriComponentsBuilder;

import com.kodaticketing.koda_ticket.attachments.dtos.TicketAttachmentResponse;
import com.kodaticketing.koda_ticket.attachments.services.TicketAttachmentService;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;



@Profile("dev")
@Tag(name = "Ticket Attachment", description = "Upload dan Download")
@RestController
@RequestMapping("/api/v1/ticket/{ticketId}/attachments")
@RequiredArgsConstructor
public class TicketAttachmentController {
    private final TicketAttachmentService service;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<TicketAttachmentResponse> upload(@PathVariable("ticketId") long ticketId, @RequestParam("file") MultipartFile file) {
        var attachment = service.upload(ticketId, file);
        URI location = UriComponentsBuilder.fromPath("/api/v1/ticket/{ticketId}/attachments/{fileId}/download")
                                .buildAndExpand(ticketId,attachment.id()).toUri();
        
        return  ResponseEntity.created(location).body(TicketAttachmentResponse.from(attachment));
    }

    @GetMapping("/{fileId}/download")
    public ResponseEntity<Resource> download(@PathVariable("ticketId") long ticketId, @PathVariable("fileId") UUID fileId) {
        var result = service.download(ticketId, fileId);
        var metaData = result.metaData();
        String disposition = ContentDisposition.attachment().filename(metaData.originalFilename(), StandardCharsets.UTF_8).build().toString();


        return  ResponseEntity.ok()
            .contentType(MediaType.parseMediaType(metaData.contentType()))
            .contentLength(metaData.fileSize())
            .header(HttpHeaders.CONTENT_DISPOSITION, disposition)
            .cacheControl(CacheControl.noStore())
            .body(result.resource());
    }
    
    
}
