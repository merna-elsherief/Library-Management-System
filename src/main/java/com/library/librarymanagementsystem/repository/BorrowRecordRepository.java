package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.entity.BorrowRecord;
import com.library.librarymanagementsystem.entity.enums.BorrowStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {


    List<BorrowRecord> findAllByMemberId(Long memberId);


    List<BorrowRecord> findAllByBookCopyId(Long bookCopyId);


    List<BorrowRecord> findAllByStatus(BorrowStatus status);


    boolean existsByBookCopyIdAndStatus(
            Long bookCopyId,
            BorrowStatus status
    );

}