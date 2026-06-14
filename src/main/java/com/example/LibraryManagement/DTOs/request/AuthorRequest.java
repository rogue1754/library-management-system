package com.example.LibraryManagement.DTOs.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class AuthorRequest {
    @NotBlank(message = "Name cannot be blank.")

    private String name;
    @Email(message = "Invaild email format.")
    private String email;
    private String country;
}
