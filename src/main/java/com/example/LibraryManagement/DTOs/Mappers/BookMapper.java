package com.example.LibraryManagement.DTOs.Mappers;

import com.example.LibraryManagement.DTOs.request.BookRequest;
import com.example.LibraryManagement.DTOs.response.BookResponse;
import com.example.LibraryManagement.Models.Book;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;


@Mapper(componentModel = "spring")
public interface BookMapper {
     Book bookRequestToBookMapper(BookRequest request);
     BookResponse bookToBookResponse(Book book);
     Book updateBookByBookRequest(BookRequest request, @MappingTarget Book book);
}
