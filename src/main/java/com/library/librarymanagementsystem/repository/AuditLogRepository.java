package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.entity.AuditLog;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    @Override
    @EntityGraph(attributePaths = "user")
    List<AuditLog> findAll();

    @EntityGraph(attributePaths = "user")
    List<AuditLog> findByUserId(Long userId);

    @EntityGraph(attributePaths = "user")
    List<AuditLog> findByEntityName(String entityName);

}