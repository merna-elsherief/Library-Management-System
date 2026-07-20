package com.library.librarymanagementsystem.dto.response;

import com.library.librarymanagementsystem.entity.enums.BookCopyStatus;

import java.time.LocalDateTime;

public record BookCopyResponse(

        Long id,

        String barcode,

        BookCopyStatus status,

        Long bookId,

        String bookTitle,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {
}