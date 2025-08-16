package com.kgn.catservice.exception;

public class PetNotFoundException extends RuntimeException {
    public PetNotFoundException(String message) {
        super(message);
    }
    public PetNotFoundException() { }
}
