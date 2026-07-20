package com.library.librarymanagementsystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AuditLogRequest(

        @NotNull
        Long userId,

        @NotBlank
        String action,

        @NotBlank
        String entityName,

        Long entityId,

        String details

) {}