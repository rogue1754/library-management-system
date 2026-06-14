package com.example.LibraryManagement.Controller;

import com.example.LibraryManagement.DTOs.request.BookRequest;
import com.example.LibraryManagement.DTOs.response.BookResponse;
import com.example.LibraryManagement.Service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {
    @Autowired
    BookService service;
    @GetMapping("/books")
    public ResponseEntity<List<BookResponse>> getBooks(@RequestParam int pgno, @RequestParam int pgsize)
    {
        List<BookResponse> books=service.getAllBooks(PageRequest.of(pgno,pgsize));
        return ResponseEntity.ok(books);
    }
    @GetMapping("/book/{id}")
    public ResponseEntity<BookResponse> getBook(@PathVariable Integer id)
    {
        return ResponseEntity.ok(service.getBookById(id));
    }
    @PostMapping("/book")
    public ResponseEntity<String> putBook(@Valid @RequestBody BookRequest request)
    {
        service.addBook(request);
        return ResponseEntity.ok().body("Book added Successfully");
    }
    @PutMapping("/book/{id}")
    public ResponseEntity<String> updateBook(@Valid @RequestBody BookRequest request, @PathVariable Integer id)
    {
        service.updateBook(request,id);
        return ResponseEntity.ok().body("Book Updated Successfully");
    }
    @DeleteMapping("/book/{id}")
            public ResponseEntity<String> deleteBook(@PathVariable Integer id)
    {
        service.deleteBook(id);
        return ResponseEntity.ok().body("Book Deleted Successfully");
    }

    @GetMapping("/book/search")
    public ResponseEntity<List<BookResponse>> searchingBook(@RequestParam String keyword, @RequestParam int pgno, @RequestParam int pgsize)
    {
        List<BookResponse> response=service.getBooksBySearch(keyword, PageRequest.of(pgno,pgsize));
        return ResponseEntity.ok().body(response);

    }
}
