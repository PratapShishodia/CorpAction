package com.corpAction.logging;

import com.corpAction.logging.aspect.LoggingAspect;
import com.corpAction.logging.config.LoggingProperties;
import com.corpAction.logging.filter.CorrelationIdFilter;
import com.corpAction.logging.filter.HttpRequestLoggingFilter;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import com.corpAction.logging.config.CorrelationIdClientConfiguration;
import org.springframework.context.annotation.Import;

@Import(CorrelationIdClientConfiguration.class)
@AutoConfiguration
@EnableConfigurationProperties(LoggingProperties.class)
@EnableAspectJAutoProxy
@ConditionalOnProperty(
        prefix = "corpaction.logging",
        name = "enabled",
        havingValue = "true",
        matchIfMissing = true
)
public class LoggingAutoConfiguration {

    @Bean
    @ConditionalOnProperty(
            prefix = "corpaction.logging",
            name = "aop-enabled",
            havingValue = "true",
            matchIfMissing = true
    )
    public LoggingAspect loggingAspect() {
        return new LoggingAspect();
    }

    @Bean
    @ConditionalOnWebApplication(
            type = ConditionalOnWebApplication.Type.SERVLET
    )
    public FilterRegistrationBean<CorrelationIdFilter> correlationIdFilter() {

        FilterRegistrationBean<CorrelationIdFilter> registration =
                new FilterRegistrationBean<>();

        registration.setFilter(new CorrelationIdFilter());
        registration.addUrlPatterns("/*");
        registration.setName("correlationIdFilter");
        registration.setOrder(1);

        return registration;
    }

    @Bean
    @ConditionalOnWebApplication(
            type = ConditionalOnWebApplication.Type.SERVLET
    )
    @ConditionalOnProperty(
            prefix = "corpaction.logging",
            name = "request-logging-enabled",
            havingValue = "true",
            matchIfMissing = true
    )
    public FilterRegistrationBean<HttpRequestLoggingFilter> httpRequestLoggingFilter() {

        FilterRegistrationBean<HttpRequestLoggingFilter> registration =
                new FilterRegistrationBean<>();

        registration.setFilter(new HttpRequestLoggingFilter());
        registration.addUrlPatterns("/*");
        registration.setName("httpRequestLoggingFilter");
        registration.setOrder(2);

        return registration;
    }
}