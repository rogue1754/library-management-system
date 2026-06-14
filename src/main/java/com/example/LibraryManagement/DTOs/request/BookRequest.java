package com.example.LibraryManagement.DTOs.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class BookRequest {
    @NotBlank(message = "Title cannot be blank.")
    private  String title;
    @NotBlank(message = "Isbn cannot be blank.")
    @Pattern(regexp = "^[0-9]{13}$", message = "Invalid isbn")
    private String isbn;
    @NotNull(message = "PublicationYear cannot be blank.")
    @Positive
    private Integer publicationYear;
    @NotNull(message = "TotalCopies cannot be blank.")
    @Positive
    private Integer totalCopies;
    @NotNull(message = "AvailableCopies cannot be blank.")
    @Positive
    private Integer availableCopies;
    @NotNull(message = "authorID cannot be blank")
    @Positive
    private Integer authorID;
}
