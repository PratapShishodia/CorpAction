package com.corpAction.logging.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class HttpRequestLoggingFilter extends OncePerRequestFilter {

    private static final Logger log =
            LoggerFactory.getLogger(HttpRequestLoggingFilter.class);

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        long startTime = System.currentTimeMillis();

        String method = request.getMethod();
        String uri = request.getRequestURI();

        log.info("Incoming request: {} {}", method, uri);

        try {
            filterChain.doFilter(request, response);

        } catch (Exception exception) {

            long duration = System.currentTimeMillis() - startTime;

            log.error(
                    "Request failed: {} {} | Duration: {} ms | Error: {}",
                    method,
                    uri,
                    duration,
                    exception.getMessage()
            );

            throw exception;

        } finally {

            long duration = System.currentTimeMillis() - startTime;

            log.info(
                    "Request completed: {} {} | Status: {} | Duration: {} ms",
                    method,
                    uri,
                    response.getStatus(),
                    duration
            );
        }
    }
}