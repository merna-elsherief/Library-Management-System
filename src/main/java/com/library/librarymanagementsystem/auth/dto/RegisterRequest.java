package com.library.librarymanagementsystem.auth.dto;

import com.library.librarymanagementsystem.entity.enums.UserRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

        @NotBlank(message = "Username is required")
        @Size(max = 255)
        String username,


        @NotBlank(message = "Password is required")
        @Size(min = 8, message = "Password must be at least 8 characters")
        String password,


        @NotNull(message = "Role is required")
        UserRole role

) {
}