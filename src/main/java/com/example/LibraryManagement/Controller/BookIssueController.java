package com.example.LibraryManagement.Controller;

import com.example.LibraryManagement.DTOs.request.BookIssueRequest;
import com.example.LibraryManagement.DTOs.response.IssueRecordResponse;
import com.example.LibraryManagement.Service.BookIssueService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class BookIssueController {
    @Autowired
    BookIssueService service;
    @PostMapping("/IssueBook")
    public ResponseEntity<String> issueBookToMember(@Valid @RequestBody BookIssueRequest request)
    {
       service.issueBook(request);
       return ResponseEntity.ok().body("Book "+request.getBookID()+" issued to"+ request.getMemberID());
    }
    @GetMapping("/IssueBook/{id}/return")
    public ResponseEntity<String> returnBookByMember(@PathVariable Integer id)
    {
        service.returnBook(id);
        return ResponseEntity.accepted().body("Book Returned Successfully");
    }
    @GetMapping("/IssueRecord/{id}")
    public ResponseEntity<IssueRecordResponse> getIssueRecordByID(@PathVariable Integer id)
    {
        return ResponseEntity.ok(service.getIssueRecord(id));
    }
}
