package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.dto.request.AuditLogRequest;
import com.library.librarymanagementsystem.dto.response.AuditLogResponse;

import java.util.List;

public interface AuditLogService {

    AuditLogResponse create(AuditLogRequest request);

    List<AuditLogResponse> findAll();

    List<AuditLogResponse> findByUser(Long userId);

    List<AuditLogResponse> findByEntityName(String entityName);

}