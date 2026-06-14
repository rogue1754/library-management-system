package com.example.LibraryManagement.DTOs.response;

import com.example.LibraryManagement.Models.Book;
import com.example.LibraryManagement.Models.Member;
import lombok.Data;

import java.time.LocalDate;
@Data
public class IssueRecordResponse {
    private Member member;
    private Book book;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private String status;
}
