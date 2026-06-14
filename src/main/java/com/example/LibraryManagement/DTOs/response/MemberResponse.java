package com.example.LibraryManagement.DTOs.response;

import com.example.LibraryManagement.Models.IssueRecord;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class MemberResponse {
    private String name;
    private String email;
    private String phoneNumber;
    private LocalDate membershipDate;
    private List<IssueRecord> issueRecordList;
}
