package com.example.LibraryManagement.DTOs.response;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class AuthorResponse {
    private String name;
    private String email;
    private String country;
    private List<String> Books= new ArrayList<>();
}

