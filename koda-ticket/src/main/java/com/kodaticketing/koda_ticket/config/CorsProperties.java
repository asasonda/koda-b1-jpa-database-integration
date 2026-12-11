package com.kodaticketing.koda_ticket.config;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "koda-ticket.cors")
public record CorsProperties(
    List<String> allowedOrigins
) {
    public CorsProperties{
        allowedOrigins = allowedOrigins == null
        ? List.of()
        : List.copyOf(allowedOrigins);

        for(String origin : allowedOrigins){
            if(origin.isBlank() || origin.contains("*")){
                throw new IllegalArgumentException("CORS origin must be explicit and non-empty");
            }
        }
    }
}
