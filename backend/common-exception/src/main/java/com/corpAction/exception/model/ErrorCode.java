package com.corpAction.exception.model;

public enum ErrorCode {

    BUSINESS_ERROR("BUSINESS_ERROR"),

    DUPLICATE_RESOURCE("DUPLICATE_RESOURCE"),

    VALIDATION_FAILED("VALIDATION_FAILED"),

    MALFORMED_REQUEST("MALFORMED_REQUEST"),
    METHOD_NOT_ALLOWED("METHOD_NOT_ALLOWED"),

    UNSUPPORTED_MEDIA_TYPE("UNSUPPORTED_MEDIA_TYPE"),

    NOT_ACCEPTABLE("NOT_ACCEPTABLE"),

    MISSING_REQUEST_PARAMETER("MISSING_REQUEST_PARAMETER"),

    RESOURCE_NOT_FOUND("RESOURCE_NOT_FOUND"),
    INTERNAL_SERVER_ERROR("INTERNAL_SERVER_ERROR");

    private final String code;

    ErrorCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}