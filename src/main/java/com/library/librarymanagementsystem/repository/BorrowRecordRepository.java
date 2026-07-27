package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.entity.BorrowRecord;
import com.library.librarymanagementsystem.entity.enums.BorrowStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {

    boolean existsByBookCopyIdAndStatus(
            Long bookCopyId,
            BorrowStatus status
    );


    @EntityGraph(attributePaths = {
            "member",
            "bookCopy",
            "bookCopy.book"
    })
    List<BorrowRecord> findAll();

    @EntityGraph(attributePaths = {
            "member",
            "bookCopy",
            "bookCopy.book"
    })
    List<BorrowRecord> findAllByMemberId(Long memberId);

    @EntityGraph(attributePaths = {
            "member",
            "bookCopy",
            "bookCopy.book"
    })
    List<BorrowRecord> findAllByBookCopyId(Long bookCopyId);

    @EntityGraph(attributePaths = {
            "member",
            "bookCopy",
            "bookCopy.book"
    })
    List<BorrowRecord> findAllByStatus(BorrowStatus status);

    @EntityGraph(attributePaths = {
            "member",
            "bookCopy",
            "bookCopy.book"
    })
    Optional<BorrowRecord> findBorrowRecordById(Long id);

}