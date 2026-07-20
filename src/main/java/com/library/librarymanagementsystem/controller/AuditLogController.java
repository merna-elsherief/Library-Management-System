package com.library.librarymanagementsystem.controller;


import com.library.librarymanagementsystem.dto.request.AuditLogRequest;
import com.library.librarymanagementsystem.dto.response.AuditLogResponse;
import com.library.librarymanagementsystem.service.AuditLogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/audit-logs")
@RequiredArgsConstructor
public class AuditLogController {


    private final AuditLogService auditLogService;


    @PostMapping
    public ResponseEntity<AuditLogResponse> create(
            @Valid @RequestBody AuditLogRequest request
    ){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(auditLogService.create(request));
    }



    @GetMapping
    public ResponseEntity<List<AuditLogResponse>> findAll(){

        return ResponseEntity.ok(
                auditLogService.findAll()
        );
    }



    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AuditLogResponse>> findByUser(
            @PathVariable Long userId
    ){

        return ResponseEntity.ok(
                auditLogService.findByUser(userId)
        );
    }



    @GetMapping("/entity/{entityName}")
    public ResponseEntity<List<AuditLogResponse>> findByEntityName(
            @PathVariable String entityName
    ){

        return ResponseEntity.ok(
                auditLogService.findByEntityName(entityName)
        );
    }

}