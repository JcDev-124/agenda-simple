package com.agenda.exceptions;

public class CustomerAlreadyExistsException extends RuntimeException {
    
    public CustomerAlreadyExistsException(String document) {
        super("Cliente com documento " + document + " já existe");
    }
} 