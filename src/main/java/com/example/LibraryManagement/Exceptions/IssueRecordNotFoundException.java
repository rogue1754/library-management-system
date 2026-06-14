package com.example.LibraryManagement.Exceptions;

public class IssueRecordNotFoundException extends RuntimeException {
    public IssueRecordNotFoundException(String message) {
        super(message);
    }
}
