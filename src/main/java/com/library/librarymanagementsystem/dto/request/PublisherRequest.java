package com.library.librarymanagementsystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PublisherRequest(

        @NotBlank(message = "Publisher name is required")
        @Size(max = 255)
        String name

) {
}