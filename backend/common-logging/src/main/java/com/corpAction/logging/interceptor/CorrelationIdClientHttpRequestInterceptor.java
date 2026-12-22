package com.corpAction.logging.interceptor;

import com.corpAction.logging.filter.CorrelationIdFilter;

import org.slf4j.MDC;

import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;

import java.io.IOException;

public class CorrelationIdClientHttpRequestInterceptor
        implements ClientHttpRequestInterceptor {

    @Override
    public ClientHttpResponse intercept(
            HttpRequest request,
            byte[] body,
            ClientHttpRequestExecution execution
    ) throws IOException {

        String correlationId = MDC.get("correlationId");

        if (correlationId != null && !correlationId.isBlank()) {
            request.getHeaders().set(
                    CorrelationIdFilter.CORRELATION_ID_HEADER,
                    correlationId
            );
        }

        return execution.execute(request, body);
    }
}