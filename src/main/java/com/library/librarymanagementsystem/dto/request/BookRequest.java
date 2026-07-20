package com.library.librarymanagementsystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record BookRequest(

        @NotBlank(message = "ISBN is required")
        @Size(max = 20)
        String isbn,

        @NotBlank(message = "Title is required")
        @Size(max = 255)
        String title,

        @Size(max = 100)
        String edition,

        String summary,

        @Size(max = 50)
        String language,

        Integer publicationYear,

        @Size(max = 500)
        String coverImageUrl,

        @NotNull(message = "Publisher is required")
        Long publisherId,

        Set<Long> authorIds,

        Set<Long> categoryIds
) {
}