package com.javaweb.CustomExceptions;

public class FieldRequireException extends RuntimeException {
    public FieldRequireException(String s) {
        super(s);
    }
}
