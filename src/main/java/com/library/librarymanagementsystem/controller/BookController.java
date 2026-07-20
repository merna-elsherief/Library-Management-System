package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.dto.request.BookRequest;
import com.library.librarymanagementsystem.dto.response.BookResponse;
import com.library.librarymanagementsystem.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;


    @PostMapping
    public ResponseEntity<BookResponse> create(
            @Valid @RequestBody BookRequest request
    ) {

        BookResponse response = bookService.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    @GetMapping
    public ResponseEntity<List<BookResponse>> findAll() {

        return ResponseEntity.ok(
                bookService.findAll()
        );
    }


    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> findById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                bookService.findById(id)
        );
    }


    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody BookRequest request
    ) {

        return ResponseEntity.ok(
                bookService.update(id, request)
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {

        bookService.delete(id);

        return ResponseEntity.noContent().build();
    }
}