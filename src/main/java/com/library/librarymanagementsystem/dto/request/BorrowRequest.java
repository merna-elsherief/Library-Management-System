package com.library.librarymanagementsystem.dto.request;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record BorrowRequest(

        @NotNull(message = "Member is required")
        Long memberId,


        @NotNull(message = "Book copy is required")
        Long bookCopyId,


        @NotNull(message = "Due date is required")
        LocalDateTime dueDate

) {
}