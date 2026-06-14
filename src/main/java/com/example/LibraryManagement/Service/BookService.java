package com.example.LibraryManagement.Service;


import com.example.LibraryManagement.DTOs.Mappers.BookMapper;
import com.example.LibraryManagement.DTOs.request.BookRequest;
import com.example.LibraryManagement.DTOs.response.BookResponse;
import com.example.LibraryManagement.Exceptions.AuthorNotFoundException;
import com.example.LibraryManagement.Exceptions.BookNotFoundException;
import com.example.LibraryManagement.Models.Author;
import com.example.LibraryManagement.Models.Book;
import com.example.LibraryManagement.Repository.AuthorRepo;
import com.example.LibraryManagement.Repository.BookRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class BookService {
    @Autowired
    private BookRepo repo;
    @Autowired
    private AuthorRepo authorRepo;
    @Autowired
    private BookMapper mapper;
    public List<BookResponse> getAllBooks(Pageable pageable) {
        List<BookResponse> response = new ArrayList<>();
        Page<Book> pg=repo.findAll(pageable);
        for(Book book : pg.getContent()) {
            BookResponse respo = mapper.bookToBookResponse(book);
            respo.setAuthorID(book.getAuthor().getId());
            respo.setAuthorName(book.getAuthor().getName());
            response.add(respo);
        };
        return response;
    }

    public BookResponse getBookById(Integer id) {
        Book book=repo.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found by id "+id));
        BookResponse respo = mapper.bookToBookResponse(book);
        respo.setAuthorID(book.getAuthor().getId());
        respo.setAuthorName(book.getAuthor().getName());
        return respo;
    }

    public void addBook(@Valid BookRequest request) {
        Book book=mapper.bookRequestToBookMapper(request);
        Author author= authorRepo.findById(request.getAuthorID()).orElseThrow(()-> new AuthorNotFoundException("Author not found by ID" + request.getAuthorID()));
        book.setAuthor(author);
        repo.save(book);
    }

    public void updateBook(@Valid BookRequest request, Integer id) {
        Book book=repo.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found by id "+id));
        repo.save(mapper.updateBookByBookRequest(request,book));
    }

    public void deleteBook(Integer id) {
        Book book=repo.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found by id "+id));
        repo.delete(book);
    }

    public List<BookResponse> getBooksBySearch(String keyword, Pageable pageable) {
        List<BookResponse> response= new ArrayList<>();
        Page<Book> pg=repo.searchKeyword(keyword,pageable);
        for(Book book : pg.getContent()) {
            BookResponse respo = mapper.bookToBookResponse(book);
            respo.setAuthorID(book.getAuthor().getId());
            respo.setAuthorName(book.getAuthor().getName());
            response.add(respo);
        };
        return response;
    }
}
