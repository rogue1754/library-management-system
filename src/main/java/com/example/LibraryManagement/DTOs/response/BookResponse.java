package com.example.LibraryManagement.DTOs.response;
import lombok.Data;

@Data
public class BookResponse {
    private  String title;
    private Integer publicationYear;
    private Integer totalCopies;
    private Integer availableCopies;
    private String authorName;
    private Integer authorID;
}
