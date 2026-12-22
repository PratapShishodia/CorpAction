package com.corpAction.logging.filter;

import com.corpAction.logging.tracing.TraceContextManager;
import jakarta.annotation.Nonnull;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.MDC;

import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;
import java.util.regex.Pattern;

public class CorrelationIdFilter extends OncePerRequestFilter {

    public static final String CORRELATION_ID_HEADER = "X-Correlation-ID";

    private static final String CORRELATION_ID_MDC = "correlationId";

    private static final Pattern VALID_CORRELATION_ID =
            Pattern.compile("^[a-zA-Z0-9._-]{1,128}$");

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String correlationId = getOrGenerateCorrelationId(request);

        try {

            MDC.put("correlationId", correlationId);

            TraceContextManager.populateMDC();

            response.setHeader(CORRELATION_ID_HEADER, correlationId);

            filterChain.doFilter(request, response);

        } finally {

            MDC.remove("correlationId");

            TraceContextManager.clearMDC();

        }
    }

    private String getOrGenerateCorrelationId(HttpServletRequest request) {

        String correlationId =
                request.getHeader(CORRELATION_ID_HEADER);

        if (correlationId != null &&
                VALID_CORRELATION_ID.matcher(correlationId).matches()) {

            return correlationId;
        }

        return UUID.randomUUID().toString();
    }
}