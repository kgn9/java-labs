package com.kgn.controller;

public class OwnerNotFoundException extends RuntimeException {
    public OwnerNotFoundException() { }
    public OwnerNotFoundException(String message) {
        super(message);
    }
}
