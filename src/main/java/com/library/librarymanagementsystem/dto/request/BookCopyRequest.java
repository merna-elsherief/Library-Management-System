package com.library.librarymanagementsystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record BookCopyRequest(

        @NotBlank(message = "Barcode is required")
        @Size(max = 100)
        String barcode,

        @NotNull(message = "Book is required")
        Long bookId

) {
}