package com.corpAction.logging.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "corpaction.logging")
public class LoggingProperties {

    private boolean enabled = true;

    private boolean aopEnabled = true;

    private boolean requestLoggingEnabled = true;

    private boolean logArguments = false;

    private boolean logResponse = false;

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isAopEnabled() {
        return aopEnabled;
    }

    public void setAopEnabled(boolean aopEnabled) {
        this.aopEnabled = aopEnabled;
    }

    public boolean isRequestLoggingEnabled() {
        return requestLoggingEnabled;
    }

    public void setRequestLoggingEnabled(boolean requestLoggingEnabled) {
        this.requestLoggingEnabled = requestLoggingEnabled;
    }

    public boolean isLogArguments() {
        return logArguments;
    }

    public void setLogArguments(boolean logArguments) {
        this.logArguments = logArguments;
    }

    public boolean isLogResponse() {
        return logResponse;
    }

    public void setLogResponse(boolean logResponse) {
        this.logResponse = logResponse;
    }
}