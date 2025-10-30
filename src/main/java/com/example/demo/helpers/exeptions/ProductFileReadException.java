package com.example.demo.helpers.exeptions;

public class ProductFileReadException extends RuntimeException {
    public ProductFileReadException(String message, Throwable cause) {
        super(message, cause);
    }
}
