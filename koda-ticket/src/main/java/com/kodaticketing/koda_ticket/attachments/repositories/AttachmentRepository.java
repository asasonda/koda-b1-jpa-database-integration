package com.kodaticketing.koda_ticket.attachments.repositories;

import java.util.Optional;
import java.util.UUID;

import com.kodaticketing.koda_ticket.attachments.models.TicketAttachment;

public interface  AttachmentRepository {
    boolean insertIfAbsent(TicketAttachment attachment);
    Optional<TicketAttachment> findById(UUID fileId);
}
