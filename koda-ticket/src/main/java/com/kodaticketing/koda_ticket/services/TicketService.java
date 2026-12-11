package com.kodaticketing.koda_ticket.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kodaticketing.koda_ticket.Exception.InvalidTicketRequestException;
import com.kodaticketing.koda_ticket.Exception.TicketRuleViolationException;
import com.kodaticketing.koda_ticket.common.aspect.TrackExecutionTime;
import com.kodaticketing.koda_ticket.config.TicketProperties;
import com.kodaticketing.koda_ticket.models.Ticket;
import com.kodaticketing.koda_ticket.models.TicketPage;
import com.kodaticketing.koda_ticket.repositories.TicketRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class TicketService {
    private final TicketRepository repo;
    private final TicketProperties properties;
    // private static final int MAX_PAGE_SIZE = 100;
    // private  static final BigDecimal MIN_TICKET_PRICE = new BigDecimal("10000"); 

    // untuk coba proxy
    public Optional<Ticket> findByIdSelfInvocation(long id){
        return this.findById(id);
    }

    @TrackExecutionTime
    @Transactional(readOnly = true)
    public Optional<Ticket> findById(long id){
        validateId(id);
        return repo.findById(id);
    }

    // @TrackExecutionTime
    // public List<Ticket> getAllTicket(){
    //     return repo.getAllTicket();
    // }

    @TrackExecutionTime
    // transactional untuk change tracking (tracking)
    @Transactional
    public Ticket addTicket(String evenName, BigDecimal price, int availableStock){
        validatePrice(price);
        Ticket ticket = new Ticket(normalizeName(evenName), price, availableStock);
        return repo.save(ticket);
    }

    @TrackExecutionTime
    @Transactional(readOnly = true)
    public TicketPage findPage(long afterId, int size){
        if(afterId < 0){
            throw new  InvalidTicketRequestException("Id tidak boleh negative");
        }

        if(size < 1 || size > properties.maxPageSize()){
            throw new InvalidTicketRequestException("Page must be between 1 and 100");
        }

        var pageable = PageRequest.of(0, size + 1);

        List<Ticket> results = repo.findByIdGreaterThanOrderByIdAsc(afterId, pageable);
        boolean hasMore = results.size() > size;
        List<Ticket> items =hasMore ? results.subList(0, size) : results;

        Long nextCursor = hasMore ? items.getLast().getId() : null;

        return  new TicketPage(items, nextCursor);
    }

    @TrackExecutionTime
    @Transactional
    public Optional<Ticket> update(long id, String evenName, BigDecimal price, int availableStock){
        validateId(id);
        validatePrice(price);

        return repo.findById(id)
            .map(ticket -> {
                ticket.updateDetail(normalizeName(evenName), price, availableStock);
                return  repo.save(ticket);
            });

        // Ticket replacement = new Ticket(id, normalizeName(evenName), price, availableStock);

    }

    @TrackExecutionTime
    @Transactional
    public boolean deleteById(long id){
        validateId(id);
        // return  repo.deleteById(id);
        return repo.findById(id).map(ticket -> {
            repo.delete(ticket);
            return true;
        }).orElse(false);

    }



    private void validatePrice(BigDecimal price){
        if(price == null || price.compareTo(properties.minPrice()) < 0){
            throw new TicketRuleViolationException("Minimum Ticket price is 10rb");
        }
    }

    private void validateId(long id){
        if(id <= 0){
            throw new InvalidTicketRequestException("Ticket ID <= 0");
        }
    }

    private String normalizeName(String evenName){
        return evenName == null ? null : evenName.strip();
    }

}
