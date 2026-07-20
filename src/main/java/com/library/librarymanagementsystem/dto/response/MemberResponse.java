package com.library.librarymanagementsystem.dto.response;

import java.time.LocalDateTime;

public record MemberResponse(

        Long id,

        String name,

        String email,

        String phoneNumber,

        String address,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {
}