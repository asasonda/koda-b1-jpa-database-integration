// package com.kodaticketing.koda_ticket.Ticket.repository;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertFalse;

// import java.math.BigDecimal;
// import java.util.ArrayList;
// import java.util.List;
// import java.util.concurrent.Callable;
// import java.util.concurrent.Executors;
// import java.util.concurrent.Future;
// import java.util.concurrent.TimeUnit;

// import org.junit.jupiter.api.Test;

// import com.kodaticketing.koda_ticket.models.Ticket;
// import com.kodaticketing.koda_ticket.repositories.InMemoryTicketRepository;

// public class InMemoryTicketTest {
    
//     @Test
//     void shouldAllowOnlyOneInsertForSameId() throws Exception{
//         var repository = new InMemoryTicketRepository();
//         var ticket = new Ticket(
//             100L,
//             "Concurrent Ticket",
//             new BigDecimal("100000"),
//             10
//         );

//         List<Callable<Boolean>> tasks = new ArrayList<>();
//         for(int i = 0; i < 50; i++){
//             tasks.add(() -> repository.insertIfAbsent(ticket));
//         }

//         try(var executor = Executors.newFixedThreadPool(8)){
//             List<Future<Boolean>> results = executor.invokeAll(tasks, 5, TimeUnit.SECONDS);
//             int successfulInserts = 0;

//             for (Future<Boolean> result : results) {

//                 assertFalse(result.isCancelled());

//                 if (result.get()) {
//                     successfulInserts++;
//                 }

//             }

//             assertEquals(1, successfulInserts);

//             assertEquals(
//                     ticket,
//                     repository.findById(100L).orElseThrow());
//         }
//     }
// }
