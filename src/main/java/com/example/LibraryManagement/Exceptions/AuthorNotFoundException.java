package com.example.LibraryManagement.Exceptions;


public class AuthorNotFoundException extends RuntimeException{
    public AuthorNotFoundException(String message)
    {
        super(message);
    }
}
