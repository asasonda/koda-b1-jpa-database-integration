package com.kodaticketing.koda_ticket.attachments.dtos;

import java.time.Instant;
import java.util.UUID;

import com.kodaticketing.koda_ticket.attachments.models.TicketAttachment;

public record TicketAttachmentResponse(
    UUID id,
    long ticketId,
    String originalFilename,
    String contentType,
    long fileSize,
    Instant createdAt
){
    public static TicketAttachmentResponse from(TicketAttachment attachment){
        return new TicketAttachmentResponse(
            attachment.id(), 
            attachment.ticketId(), 
            attachment.originalFilename(), 
            attachment.contentType(), 
            attachment.fileSize(), 
            attachment.createAt());
    }
}
