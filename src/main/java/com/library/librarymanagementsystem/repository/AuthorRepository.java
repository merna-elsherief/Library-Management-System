package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    List<Author> findAllByDeletedAtIsNull();

    Optional<Author> findByIdAndDeletedAtIsNull(Long id);

}