package com.example.parcial2ncapas.exceptions;

public class NameAlreadyInUseException extends RuntimeException {
    public NameAlreadyInUseException(String message) {
        super(message);
    }
}
