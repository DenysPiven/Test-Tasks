package com.example.demo.exception;

public class UnsupportedStatusChangeException extends RuntimeException {
    public UnsupportedStatusChangeException(String message) {
        super(message);
    }
}
