package com.example.exception;

public class PostagemException extends RuntimeException {
    public PostagemException(String message) {
        super(message);
    }
}