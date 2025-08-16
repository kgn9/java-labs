package com.kgn.ownerservice.exception;

public class OwnerNotFoundException extends RuntimeException {
    public OwnerNotFoundException(String message) {
        super(message);
    }
    public OwnerNotFoundException() { }
}
