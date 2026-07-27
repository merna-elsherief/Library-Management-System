package com.library.librarymanagementsystem.service.impl;

import com.library.librarymanagementsystem.dto.request.AuditLogRequest;
import com.library.librarymanagementsystem.dto.response.AuditLogResponse;
import com.library.librarymanagementsystem.entity.AuditLog;
import com.library.librarymanagementsystem.entity.User;
import com.library.librarymanagementsystem.exception.ResourceNotFoundException;
import com.library.librarymanagementsystem.mapper.AuditLogMapper;
import com.library.librarymanagementsystem.repository.AuditLogRepository;
import com.library.librarymanagementsystem.repository.UserRepository;
import com.library.librarymanagementsystem.service.AuditLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Transactional
public class AuditLogServiceImpl implements AuditLogService {


    private final AuditLogRepository auditLogRepository;
    private final UserRepository userRepository;
    private final AuditLogMapper auditLogMapper;


    @Override
    public AuditLogResponse create(AuditLogRequest request) {


        User user = userRepository.findById(request.userId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + request.userId()
                        )
                );


        AuditLog auditLog = AuditLog.builder()
                .user(user)
                .action(request.action())
                .entityName(request.entityName())
                .entityId(request.entityId())
                .details(request.details())
                .build();


        AuditLog savedLog = auditLogRepository.save(auditLog);


        return auditLogMapper.toResponse(savedLog);
    }


    @Override
    public List<AuditLogResponse> findAll() {

        return auditLogRepository.findAll()
                .stream()
                .map(auditLogMapper::toResponse)
                .collect(Collectors.toList());
    }


    @Override
    public List<AuditLogResponse> findByUser(Long userId) {


        return auditLogRepository.findByUserId(userId)
                .stream()
                .map(auditLogMapper::toResponse)
                .collect(Collectors.toList());
    }


    @Override
    public List<AuditLogResponse> findByEntityName(String entityName) {


        return auditLogRepository.findByEntityName(entityName)
                .stream()
                .map(auditLogMapper::toResponse)
                .collect(Collectors.toList());
    }

}