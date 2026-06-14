package com.example.LibraryManagement.Service;

import com.example.LibraryManagement.DTOs.Mappers.BookIssueMapper;
import com.example.LibraryManagement.DTOs.request.BookIssueRequest;
import com.example.LibraryManagement.DTOs.response.IssueRecordResponse;
import com.example.LibraryManagement.Exceptions.BookNotFoundException;
import com.example.LibraryManagement.Exceptions.IssueRecordNotFoundException;
import com.example.LibraryManagement.Exceptions.MemberNotFoundException;
import com.example.LibraryManagement.Exceptions.NoAvailableCopiesException;
import com.example.LibraryManagement.Models.Book;
import com.example.LibraryManagement.Models.IssueRecord;
import com.example.LibraryManagement.Models.Member;
import com.example.LibraryManagement.Repository.BookIssueRepo;
import com.example.LibraryManagement.Repository.BookRepo;
import com.example.LibraryManagement.Repository.MemberRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class BookIssueService {
    @Autowired
    private BookIssueRepo repo;
    @Autowired
    private BookRepo bookRepo;
    @Autowired
    private MemberRepo memberRepo;
    @Autowired
    private BookIssueMapper mapper;
    public void issueBook(@Valid BookIssueRequest request) {
        Member member= memberRepo.findById(request.getMemberID()).orElseThrow(()-> new MemberNotFoundException("Member ID is Invalid"));
        Book book = bookRepo.findById(request.getBookID()).orElseThrow(()-> new BookNotFoundException("Book ID is Invalid"));
        if(book.getAvailableCopies()<=0)
        {
            throw new NoAvailableCopiesException("Book is not available");
        }

        IssueRecord record=mapper.bookIssueRequestToIssueRecordMapper(request);

        book.setAvailableCopies(book.getAvailableCopies()-1);
        bookRepo.save(book);

        record.setBook(book);
        record.setMember(member);
        record.setIssueDate(LocalDate.now());
        record.setDueDate(record.getIssueDate().plusDays(15));
        record.setReturnDate(null);
        record.setStatus("Issued");
        repo.save(record);
    }

    public void returnBook(Integer id) {
        IssueRecord record= repo.findById(id).orElseThrow(()-> new IssueRecordNotFoundException("IssueRecord not found by id "+id));
        record.setReturnDate(LocalDate.now());
        record.setStatus("Returned");
        repo.save(record);
        Book book=record.getBook();
        book.setAvailableCopies(book.getAvailableCopies()+1);
        bookRepo.save(book);
    }

    public IssueRecordResponse getIssueRecord(Integer id) {
        IssueRecord record= repo.findById(id).orElseThrow(()-> new IssueRecordNotFoundException("IssueRecord not found by id "+id));
        return mapper.issueRecordToIssueRecordResponse(record);
    }
}
