// package com.kodaticketing.koda_ticket.Ticket.service;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertTrue;
// import static org.mockito.Mockito.verify;
// import static org.mockito.Mockito.when;

// import java.math.BigDecimal;
// import java.util.Optional;

// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;
// import org.junit.jupiter.api.extension.ExtendWith;
// import org.mockito.Mock;
// import org.mockito.junit.jupiter.MockitoExtension;

// import com.kodaticketing.koda_ticket.config.TicketProperties;
// import com.kodaticketing.koda_ticket.models.Ticket;
// import com.kodaticketing.koda_ticket.repositories.TicketRepository;
// import com.kodaticketing.koda_ticket.services.TicketService;

// @ExtendWith(MockitoExtension.class)
// public class TicketServiceTest {
//     @Mock
//     private TicketRepository repository;
//     private TicketService service;

//     @BeforeEach
//     void setup(){
//         TicketProperties properties = new TicketProperties(new BigDecimal("1000"), 20);
//         service = new TicketService(repository, properties);
//     }

//     @Test
//     void shouldReturnTicketWhenIdExists(){
//         Ticket ticket = new Ticket(1L, "Testtt", new BigDecimal("30000"), 5);
//         when(repository.findById(1L)).thenReturn(Optional.of(ticket));

//         // Act
//         Optional<Ticket> result = service.findById(1L);

//         // assert
//         assertTrue(result.isPresent());
//         assertEquals(ticket, result.orElseThrow());

//         verify(repository).findById(1L);
//     }

//     @Test
//     void shouldReturnEmptyWhenTicketDoesNotExists(){
//         // arrage
//         when(repository.findById(999L)).thenReturn(Optional.empty());

//         Optional<Ticket> result = service.findById(999L);

//         // assert
//         assertTrue(result.isEmpty());
//         verify(repository).findById(999L);
//     }
// }
