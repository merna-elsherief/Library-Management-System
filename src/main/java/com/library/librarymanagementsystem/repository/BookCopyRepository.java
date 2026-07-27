package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.entity.BookCopy;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookCopyRepository extends JpaRepository<BookCopy, Long> {

    Optional<BookCopy> findByBarcodeAndDeletedAtIsNull(String barcode);

    boolean existsByBarcodeAndDeletedAtIsNull(String barcode);

    @EntityGraph(attributePaths = "book")
    Optional<BookCopy> findByIdAndDeletedAtIsNull(Long id);

    @EntityGraph(attributePaths = "book")
    List<BookCopy> findAllByDeletedAtIsNull();

    @EntityGraph(attributePaths = "book")
    List<BookCopy> findByBookIdAndDeletedAtIsNull(Long bookId);

}