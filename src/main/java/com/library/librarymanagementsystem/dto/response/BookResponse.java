package com.library.librarymanagementsystem.dto.response;

import java.time.LocalDateTime;
import java.util.Set;

public record BookResponse(

        Long id,

        String isbn,

        String title,

        String edition,

        String summary,

        String language,

        Integer publicationYear,

        String coverImageUrl,

        Long publisherId,

        String publisherName,

        Set<Long> authorIds,

        Set<String> authorNames,

        Set<Long> categoryIds,

        Set<String> categoryNames,

        LocalDateTime createdAt,

        LocalDateTime updatedAt
) {
}