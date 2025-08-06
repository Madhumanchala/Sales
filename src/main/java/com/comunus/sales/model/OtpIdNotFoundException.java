package com.comunus.sales.model;


public class OtpIdNotFoundException extends RuntimeException {
    public OtpIdNotFoundException(String message) {
        super(message);
    }
}