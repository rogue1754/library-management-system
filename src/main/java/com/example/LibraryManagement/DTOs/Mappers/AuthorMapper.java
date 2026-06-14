package com.example.LibraryManagement.DTOs.Mappers;

import com.example.LibraryManagement.DTOs.request.AuthorRequest;
import com.example.LibraryManagement.DTOs.response.AuthorResponse;
import com.example.LibraryManagement.Models.Author;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AuthorMapper {

    Author authorRequestToAuthorMapper(AuthorRequest author);
    AuthorResponse authorToAuthorResponse(Author author);
    Author updateRequestToAuthor(AuthorRequest request,@MappingTarget Author author);

}
