package com.progresssoft.Bloomberg.exception;

public enum ErrorCode {

    INVALID_DEAL_INPUT("DEAL-400-INVALID"),
    DUPLICATE_DEAL("DEAL-409-DUPLICATE"),
    INVALID_PATH_PARAMETER("DEAL-400-PATH"),
    INTERNAL_ERROR("DEAL-500");

    private final String code;

    ErrorCode(String code) {
        this.code = code;
    }

    public String get() {
        return this.code;
    }
}
