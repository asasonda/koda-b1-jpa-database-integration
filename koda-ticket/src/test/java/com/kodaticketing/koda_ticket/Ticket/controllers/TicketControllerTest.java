// package com.kodaticketing.koda_ticket.Ticket.controllers;

// import static org.mockito.Mockito.verify;
// import static org.mockito.Mockito.verifyNoInteractions;
// import static org.mockito.Mockito.when;
// import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
// import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
// import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
// import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
// import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
// import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// import java.math.BigDecimal;
// import java.util.Optional;

// import org.junit.jupiter.api.Test;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.boot.context.properties.EnableConfigurationProperties;
// import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
// import org.springframework.http.MediaType;
// import org.springframework.test.context.ActiveProfiles;
// import org.springframework.test.context.bean.override.mockito.MockitoBean;
// import org.springframework.test.web.servlet.MockMvc;

// import com.kodaticketing.koda_ticket.Exception.TicketRuleViolationException;
// import com.kodaticketing.koda_ticket.config.CorsProperties;
// import com.kodaticketing.koda_ticket.controllers.TicketController;
// import com.kodaticketing.koda_ticket.models.Ticket;
// import com.kodaticketing.koda_ticket.services.TicketService;

// @WebMvcTest(TicketController.class)
// @ActiveProfiles("test")
// @EnableConfigurationProperties(CorsProperties.class)
// public class TicketControllerTest {
    

//     @Autowired
//     private MockMvc mockMvc;
    
//     @MockitoBean
//     private TicketService service;
    
//     @Test
//     void shouldReturnTicketWhenIdExists()
//             throws Exception {
    
//         Ticket ticket = new Ticket(
//                 1L,
//                 "Nyanyi Ucup",
//                 new BigDecimal("30000"),
//                 5);
    
//         when(service.findById(1L))
//                 .thenReturn(Optional.of(ticket));
    
//         mockMvc.perform(
//                 get("/api/v1/ticket/1")
//                         .accept(MediaType.APPLICATION_JSON))
//                 .andExpect(status().isOk())
//                 .andExpect(content().contentTypeCompatibleWith(
//                         MediaType.APPLICATION_JSON))
//                 .andExpect(jsonPath("$.id").value(1))
//                 .andExpect(jsonPath("$.evenName").value("Nyanyi Ucup"))
//                 .andExpect(jsonPath("$.price").value(30000))
//                 .andExpect(jsonPath("$.availableStock").value(true));
    
//         verify(service).findById(1L);
//     }
    
//     @Test
//     void shouldReturn404WhenTicketDoesNotExist()
//             throws Exception {
    
//         when(service.findById(999L))
//                 .thenReturn(Optional.empty());
    
//         mockMvc.perform(
//                 get("/api/v1/ticket/999"))
//                 .andExpect(status().isNotFound());
    
//         verify(service).findById(999L);
//     }
    
//     @Test
//     void shouldReturn400WhenTicketIdIsInvalid()
//             throws Exception {
    
//         mockMvc.perform(
//                 get("/api/v1/ticket/abc"))
//                 .andExpect(status().isBadRequest());
    
//         verifyNoInteractions(service);
//     }
    
//     @Test
//     void shouldCreateTicket()
//             throws Exception {
    
//         BigDecimal price = new BigDecimal("150000");
    
//         Ticket ticket = new Ticket(
//                 4L,
//                 "Ucup Ucup",
//                 price,
//                 10);
    
//         when(service.addTicket("Ucup Ucup", price, 10))
//                 .thenReturn(ticket);
    
//         String requestBody = """
//                 {
//                     "evenName": "Ucup Ucup",
//                     "price": 150000,
//                     "availableStock": 10
//                 }
//                 """;
    
//         mockMvc.perform(
//                 post("/api/v1/ticket")
//                         .contentType(MediaType.APPLICATION_JSON)
//                         .content(requestBody))
//                 .andExpect(status().isCreated())
//                 .andExpect(header().string(
//                         "Location",
//                         "/api/v1/ticket/4"))
//                 .andExpect(jsonPath("$.id").value(4))
//                 .andExpect(jsonPath("$.evenName").value("Ucup Ucup"));
    
//         verify(service).addTicket("Ucup Ucup", price, 10);
//     }
    
//     @Test
//     void shouldRejectInvalidTicketRequest()
//             throws Exception {
    
//         String requestBody = """
//                 {
//                     "evenName": "",
//                     "price": -500,
//                     "availableStock": -1
//                 }
//                 """;
    
//         mockMvc.perform(
//                 post("/api/v1/ticket")
//                         .contentType(MediaType.APPLICATION_JSON)
//                         .content(requestBody))
//                 .andExpect(status().isBadRequest());
    
//         verifyNoInteractions(service);
//     }
    
//     @Test
//     void shouldReturn422WhenBusinessRuleFails()
//             throws Exception {
    
//         BigDecimal price = new BigDecimal("500");
    
//         when(service.addTicket("Invalid Ticket", price, 10))
//                 .thenThrow(
//                         new TicketRuleViolationException(
//                                 "Minimum ticket price is IDR 1000"));
    
//         String requestBody = """
//                 {
//                     "evenName": "Invalid Ticket",
//                     "price": 500,
//                     "availableStock": 10
//                 }
//                 """;
    
//         mockMvc.perform(
//                 post("/api/v1/ticket")
//                         .contentType(MediaType.APPLICATION_JSON)
//                         .content(requestBody))
//                 .andExpect(status().is(422))
//                 .andExpect(content().contentTypeCompatibleWith(
//                         MediaType.APPLICATION_PROBLEM_JSON))
//                 .andExpect(jsonPath("$.status").value(422))
//                 .andExpect(jsonPath("$.detail").value(
//                         "Minimum ticket price is IDR 1000"));
//     }
// }
