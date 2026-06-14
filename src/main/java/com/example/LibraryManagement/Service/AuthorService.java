package com.example.LibraryManagement.Service;

import com.example.LibraryManagement.DTOs.Mappers.AuthorMapper;
import com.example.LibraryManagement.DTOs.request.AuthorRequest;
import com.example.LibraryManagement.DTOs.response.AuthorResponse;
import com.example.LibraryManagement.Exceptions.AuthorNotFoundException;
import com.example.LibraryManagement.Models.Author;
import com.example.LibraryManagement.Repository.AuthorRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorService {
    @Autowired
    private AuthorRepo repo;
    @Autowired
    private AuthorMapper mapper;
    public void mapRequestToAuthor(@Valid AuthorRequest author) {
           Author author1 =mapper.authorRequestToAuthorMapper(author);
        repo.save(author1);
         }

    public List<AuthorResponse> getAllAuthors(Pageable pageable) {
        List<AuthorResponse> responses = new ArrayList<>();
        Page<Author> authors = repo.findAll(pageable);
        for(Author author : authors.getContent())
        {
            List<String> bookName = new ArrayList<>();
            author.getBookList().forEach(book -> {
                bookName.add(book.getTitle());
            });
            AuthorResponse response=mapper.authorToAuthorResponse(author);
            response.setBooks(bookName);
            responses.add(response);
        };
        return responses;
    }

    public AuthorResponse getAuthorById(Integer id) {
        List<String> bookName = new ArrayList<>();
        Author author=repo.findById(id).orElseThrow(()-> new AuthorNotFoundException("Author not found with id "+ id));
        author.getBookList().forEach(book -> {
            bookName.add(book.getTitle());
        });
        AuthorResponse response= mapper.authorToAuthorResponse(author);
        response.setBooks(bookName);
        return response;
    }

    public void updateAuthorByID(Integer id, @Valid AuthorRequest author) {
        Author auth =repo.findById(id).orElseThrow(() -> new AuthorNotFoundException("Author not Found to Update by id "+id));
        Author author1= mapper.updateRequestToAuthor(author,auth);
        repo.save(author1);
    }

    public void deleteAuthorById(Integer id) {
        Author auth =repo.findById(id).orElseThrow(() -> new AuthorNotFoundException("Author not Found to Update by id "+id));
    repo.delete(auth);
    }

    public List<AuthorResponse> getAuthorsBySearch(String keyword,Pageable pageable) {
        List<AuthorResponse> responses= new ArrayList<>();
        Page<Author> pg = repo.findByNameContainingIgnoreCase(keyword, pageable);
        for(Author author : pg.getContent())
                {
            List<String> bookName = new ArrayList<>();
            author.getBookList().forEach(book -> {
                bookName.add(book.getTitle());
            });
            AuthorResponse response=mapper.authorToAuthorResponse(author);
            response.setBooks(bookName);
            responses.add(response);
        };
        return responses;
    }
}

