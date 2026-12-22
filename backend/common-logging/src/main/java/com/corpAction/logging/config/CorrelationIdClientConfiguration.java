package com.corpAction.logging.config;

import com.corpAction.logging.interceptor.CorrelationIdClientHttpRequestInterceptor;

import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.web.client.RestClientCustomizer;
import org.springframework.boot.web.client.RestTemplateCustomizer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@ConditionalOnProperty(
        prefix = "corpaction.logging",
        name = "enabled",
        havingValue = "true",
        matchIfMissing = true
)
public class CorrelationIdClientConfiguration {

    @Bean
    @ConditionalOnClass(RestTemplateCustomizer.class)
    public RestTemplateCustomizer correlationIdRestTemplateCustomizer() {

        return restTemplate ->
                restTemplate.getInterceptors().add(
                        new CorrelationIdClientHttpRequestInterceptor()
                );
    }

    @Bean
    @ConditionalOnClass(RestClientCustomizer.class)
    public RestClientCustomizer correlationIdRestClientCustomizer() {

        return restClientBuilder ->
                restClientBuilder.requestInterceptor(
                        new CorrelationIdClientHttpRequestInterceptor()
                );
    }
}