package com.example.OrderService.exception;

public class InsufficientQuantityException extends  RuntimeException{

    public InsufficientQuantityException(String message) {
        super(message);
    }
}
