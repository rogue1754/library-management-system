package com.example.LibraryManagement.DTOs.Mappers;

import com.example.LibraryManagement.DTOs.request.BookIssueRequest;
import com.example.LibraryManagement.DTOs.response.IssueRecordResponse;
import com.example.LibraryManagement.Models.IssueRecord;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookIssueMapper {
    IssueRecord bookIssueRequestToIssueRecordMapper(BookIssueRequest request);
    IssueRecordResponse issueRecordToIssueRecordResponse(IssueRecord record);

}
