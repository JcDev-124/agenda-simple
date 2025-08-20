package com.agenda.exceptions;

public class CustomerNotFoundException extends RuntimeException {
    public CustomerNotFoundException(String document) {
        super("Customer with document " + document + " not found");
    }
}