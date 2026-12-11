package com.kodaticketing.koda_ticket.repositories;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.kodaticketing.koda_ticket.models.Ticket;


// public interface TicketRepository{
//     List<Ticket> getAllTicket();
//     Optional<Ticket> findById(long id);
//     Ticket addTicket(String evenName, BigDecimal price, int availableStock);

//     List<Ticket> findAfter(long afterId, int limit);
//     boolean insertIfAbsent(Ticket ticket);
//     Optional<Ticket> update(Ticket ticket);
//     boolean deleteById(long id);
// }

public interface TicketRepository extends JpaRepository<Ticket, Long>{
    List<Ticket> findByIdGreaterThanOrderByIdAsc(Long afterId, Pageable pageable);
    
}
