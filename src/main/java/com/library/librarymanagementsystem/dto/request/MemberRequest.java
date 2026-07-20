package com.library.librarymanagementsystem.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MemberRequest(

        @NotBlank(message = "Member name is required")
        @Size(max = 255)
        String name,


        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        @Size(max = 255)
        String email,


        @Size(max = 20)
        String phoneNumber,


        @Size(max = 500)
        String address

) {
}