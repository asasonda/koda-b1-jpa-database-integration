package com.kodaticketing.koda_ticket.dto;

import java.math.BigDecimal;

import com.kodaticketing.koda_ticket.models.Ticket;

public record TicketResponse (
    long id,
    String evenName,
    BigDecimal price,
    int availableStock
){
    public static TicketResponse from(Ticket ticket){
        return new TicketResponse(ticket.getId(), ticket.getEvenName(), ticket.getPrice(), ticket.getAvailableStock());
    }
}
