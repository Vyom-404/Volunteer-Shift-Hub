package edu.sst.volunteershifthub.service;

public class EmailConflictException extends RuntimeException {
    public EmailConflictException(String email) {
        super("Contact email is already in use: " + email);
    }
}
