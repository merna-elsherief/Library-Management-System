package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbnAndDeletedAtIsNull(String isbn);

    boolean existsByIsbnAndDeletedAtIsNull(String isbn);

    List<Book> findByTitleContainingIgnoreCaseAndDeletedAtIsNull(String title);

    List<Book> findAllByDeletedAtIsNull();

    Optional<Book> findByIdAndDeletedAtIsNull(Long id);
}