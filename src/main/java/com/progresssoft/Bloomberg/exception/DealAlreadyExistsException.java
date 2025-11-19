package com.progresssoft.Bloomberg.exception;

public class DealAlreadyExistsException extends RuntimeException {
    public DealAlreadyExistsException(String msg) {
        super(msg);
    }
}