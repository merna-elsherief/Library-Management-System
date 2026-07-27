package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.entity.Book;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    boolean existsByIsbnAndDeletedAtIsNull(String isbn);

    @EntityGraph(attributePaths = {
            "publisher",
            "authors",
            "categories"
    })
    List<Book> findAllByDeletedAtIsNull();

    @EntityGraph(attributePaths = {
            "publisher",
            "authors",
            "categories"
    })
    Optional<Book> findByIdAndDeletedAtIsNull(Long id);

    @EntityGraph(attributePaths = {
            "publisher",
            "authors",
            "categories"
    })
    List<Book> findByTitleContainingIgnoreCaseAndDeletedAtIsNull(String title);

    @EntityGraph(attributePaths = {
            "publisher",
            "authors",
            "categories"
    })
    Optional<Book> findByIsbnAndDeletedAtIsNull(String isbn);
}