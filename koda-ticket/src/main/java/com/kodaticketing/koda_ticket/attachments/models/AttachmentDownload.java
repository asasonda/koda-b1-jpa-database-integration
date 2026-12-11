package com.kodaticketing.koda_ticket.attachments.models;

import org.springframework.core.io.Resource;

public record AttachmentDownload (
    TicketAttachment metaData,
    Resource resource
) {}
