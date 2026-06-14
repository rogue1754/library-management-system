package com.example.LibraryManagement.DTOs.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class MemberRequest {
    @NotBlank(message = "Name cannot be blank.")
    private String name;
    @Email(message = "Invalid Format for Email")
    private String email;
    @Pattern(regexp = "(\\+91)?[6-9][0-9]{9}$", message = "Invalid PhoneNumber")
    private String phoneNumber;

}
