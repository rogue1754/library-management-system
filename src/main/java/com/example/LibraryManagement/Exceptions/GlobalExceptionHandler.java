package com.example.LibraryManagement.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
@ExceptionHandler(MethodArgumentNotValidException.class)
@ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String,String> excptions(MethodArgumentNotValidException e)
{
    Map<String,String> errors= new HashMap<>();
    e.getBindingResult().getAllErrors().forEach(error ->
    {
         String name = ((FieldError) error).getField();
         String message = e.getMessage();
         errors.put(name,message);
    });
    return errors;
}
@ExceptionHandler(AuthorNotFoundException.class)
    public ResponseEntity<?> AuthorNotFound(AuthorNotFoundException e)
{
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
}
@ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<?> BookNotFound(BookNotFoundException e)
{
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
}
    @ExceptionHandler(MemberNotFoundException.class)
    public ResponseEntity<?> MemberNotFound(MemberNotFoundException e)
    {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
    @ExceptionHandler(IssueRecordNotFoundException.class)
    public ResponseEntity<?> MemberNotFound(IssueRecordNotFoundException e)
    {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
    @ExceptionHandler(NoAvailableCopiesException.class)
    public ResponseEntity<?> NoAvailableCopies(NoAvailableCopiesException e)
    {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
}
