package com.corpAction.logging.tracing;

import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.SpanContext;

import org.slf4j.MDC;

public final class TraceContextManager {

    private static final String TRACE_ID = "traceId";
    private static final String SPAN_ID = "spanId";

    private TraceContextManager() {
    }

    public static void populateMDC() {

        SpanContext spanContext = Span.current().getSpanContext();

        if (spanContext.isValid()) {

            MDC.put(TRACE_ID, spanContext.getTraceId());

            MDC.put(SPAN_ID, spanContext.getSpanId());

        }
    }

    public static void clearMDC() {

        MDC.remove(TRACE_ID);

        MDC.remove(SPAN_ID);

    }
}