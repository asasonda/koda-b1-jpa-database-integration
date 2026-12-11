package com.kodaticketing.koda_ticket.Exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.kodaticketing.koda_ticket.common.filter.CorrelationIdFilter;
import com.kodaticketing.koda_ticket.storage.exception.AttachmentException;

@Order(Ordered.HIGHEST_PRECEDENCE)
@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(AttachmentException.class)
    public ResponseEntity<ProblemDetail> handleAttachment(AttachmentException e){
        return problem(e.getStatus(), e.getMessage());
    }

    private ResponseEntity<ProblemDetail> problem(HttpStatus status, String message){
        ProblemDetail detail = ProblemDetail.forStatusAndDetail(status, message);

        String correlationId = MDC.get(CorrelationIdFilter.MDC_KEY);
        if(correlationId != null){
            detail.setProperty("correlationId", correlationId);
        }

        return ResponseEntity.status(status).contentType(MediaType.APPLICATION_PROBLEM_JSON).body(detail);
    }
}
