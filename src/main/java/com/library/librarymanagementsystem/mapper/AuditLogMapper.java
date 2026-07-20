package com.library.librarymanagementsystem.mapper;

import com.library.librarymanagementsystem.dto.response.AuditLogResponse;
import com.library.librarymanagementsystem.entity.AuditLog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface AuditLogMapper {


    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "username", source = "user.username")
    AuditLogResponse toResponse(AuditLog auditLog);

}