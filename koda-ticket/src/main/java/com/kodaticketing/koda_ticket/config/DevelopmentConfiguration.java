package com.kodaticketing.koda_ticket.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.support.AopUtils;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.kodaticketing.koda_ticket.services.TicketService;

@Configuration(proxyBeanMethods = false)
@Profile("dev")
public class DevelopmentConfiguration {
    private static final Logger log = LoggerFactory.getLogger(
            DevelopmentConfiguration.class);

    @Bean
    public ApplicationRunner developmentStartupLogger(TicketProperties properties) {
        return args -> {
            log.info("Development environment is active");

            log.info("Ticket configuration: minPrice={}, maxPageSize={}",
                    properties.minPrice(), properties.maxPageSize());
        };
    }

    // proxy
    @Bean
    @ConditionalOnProperty(prefix = "koda-ticket.demo", name = "proxy-enabled", havingValue = "true")
    public ApplicationRunner proxyDemonstraction(TicketService ticketService){
        return args -> {
            log.info("[DEMO] Is AOP Proxy: {}", AopUtils.isAopProxy(ticketService));
            
            log.info("[DEMO] Is CGLIB Proxy: {}", AopUtils.isCglibProxy(ticketService));

            // case 1
            log.info("[DEMO] Case 1: Direct proxy invocation");
            var directResult = ticketService.findById(1L);
            log.info("[DEMO] Case 1: Ticket found: {}", directResult.isPresent());

            // case 2
            log.info("[DEMO] Case 2: Self-Invocation");
            var selfResult = ticketService.findByIdSelfInvocation(1L);
            log.info("[DEMO] case 2: Ticket found: {}", selfResult.isPresent());
        };

    }
}
