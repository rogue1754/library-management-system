package com.example.LibraryManagement.DTOs.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class BookIssueRequest {
    @NotNull(message = "MemberID cannot be null")
    @Positive(message = "MemberID should be Positive")
    private Integer memberID;

    @NotNull(message = "MemberID cannot be null")
    @Positive(message = "MemberID should be Positive")
    private Integer bookID;

}
