package com.library.librarymanagementsystem.dto.response;

import com.library.librarymanagementsystem.entity.enums.BorrowStatus;

import java.time.LocalDateTime;

public record BorrowResponse(

        Long id,

        Long memberId,

        String memberName,

        Long bookCopyId,

        String barcode,

        Long bookId,

        String bookTitle,

        LocalDateTime borrowDate,

        LocalDateTime dueDate,

        LocalDateTime returnDate,

        BorrowStatus status,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {
}