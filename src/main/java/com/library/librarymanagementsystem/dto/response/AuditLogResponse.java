package com.library.librarymanagementsystem.dto.response;

import java.time.LocalDateTime;

public record AuditLogResponse(

        Long id,

        Long userId,

        String username,

        String action,

        String entityName,

        Long entityId,

        String details,

        LocalDateTime createdAt

) {}