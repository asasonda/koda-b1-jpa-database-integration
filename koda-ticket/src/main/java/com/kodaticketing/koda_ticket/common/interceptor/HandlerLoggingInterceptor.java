package com.kodaticketing.koda_ticket.common.interceptor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class HandlerLoggingInterceptor implements HandlerInterceptor {
    private final Logger log = LoggerFactory.getLogger(HandlerLoggingInterceptor.class);

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if(handler instanceof HandlerMethod handlerMethod){
            String controllerName = handlerMethod.getBeanType().getSimpleName();
            String methodName = handlerMethod.getMethod().getName();

            log.debug("[INTERCEPTOR] before handler: {} . {}", controllerName, methodName);
        }
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView){
        if(handler instanceof HandlerMethod handlerMethod){
            log.debug("[INTERCEPTOR] after handler: {} . {}", handlerMethod.getBeanType().getSimpleName(), handlerMethod.getMethod().getName());
        }
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception exception){
        if(exception != null){
            log.debug("[INTERCEPTOR] after handler: {}", exception.getClass().getSimpleName());
        }
        log.debug("[INTERCEPTOR] MVC Processing complete: status={}", response.getStatus());
    }
}