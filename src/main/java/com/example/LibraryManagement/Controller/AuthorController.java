package com.example.LibraryManagement.Controller;

import com.example.LibraryManagement.DTOs.request.AuthorRequest;
import com.example.LibraryManagement.DTOs.response.AuthorResponse;
import com.example.LibraryManagement.Service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AuthorController {

    @Autowired
    AuthorService service;
    @PostMapping("/author")
    public ResponseEntity<?> putAuthor(@Valid @RequestBody AuthorRequest author)
    {
      service.mapRequestToAuthor(author);
        return new ResponseEntity<>("Author Added", HttpStatus.CREATED);
    }
    @GetMapping("/authors")
        public ResponseEntity<List<AuthorResponse>> getAuthors(@RequestParam(required = false, defaultValue = "1") int pgno, @RequestParam(required = false, defaultValue = "5") int pgsize)
        {

            List<AuthorResponse> authors = service.getAllAuthors(PageRequest.of(pgno-1, pgsize));
            return ResponseEntity.ok(authors);

        }
    @GetMapping("/author/{id}")
    public ResponseEntity<AuthorResponse> getAuthor(@PathVariable Integer id)
    {
        AuthorResponse author=service.getAuthorById(id);
        return ResponseEntity.ok(author);
    }
    @PutMapping("/author/{id}")
            public ResponseEntity<String> updateAuthor(@Valid @RequestBody AuthorRequest author, @PathVariable Integer id)
    {
        service.updateAuthorByID(id,author);
       return ResponseEntity.status(HttpStatus.ACCEPTED).body("Author "+id+" Updated");
    }
    @DeleteMapping("/author/{id}")
    public ResponseEntity<String> deleteAuthor(@PathVariable Integer id)
    {
        service.deleteAuthorById(id);
        return ResponseEntity.ok().body("Author Deleted");
    }

    @GetMapping("/authors/search")
    public ResponseEntity<List<AuthorResponse>> searchingAuthor(@RequestParam String keyword, @RequestParam int pgno, @RequestParam int pgsize)
    {
        List<AuthorResponse> response=service.getAuthorsBySearch(keyword, PageRequest.of(pgno,pgsize));
        return ResponseEntity.ok().body(response);

    }
}
