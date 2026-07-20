package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.dto.request.BookCopyRequest;
import com.library.librarymanagementsystem.dto.response.BookCopyResponse;
import com.library.librarymanagementsystem.service.BookCopyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/book-copies")
@RequiredArgsConstructor
public class BookCopyController {


    private final BookCopyService bookCopyService;


    @PostMapping
    public ResponseEntity<BookCopyResponse> create(
            @Valid @RequestBody BookCopyRequest request
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(bookCopyService.create(request));
    }


    @GetMapping
    public ResponseEntity<List<BookCopyResponse>> findAll() {

        return ResponseEntity.ok(
                bookCopyService.findAll()
        );
    }


    @GetMapping("/{id}")
    public ResponseEntity<BookCopyResponse> findById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                bookCopyService.findById(id)
        );
    }


    @PutMapping("/{id}")
    public ResponseEntity<BookCopyResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody BookCopyRequest request
    ) {

        return ResponseEntity.ok(
                bookCopyService.update(id, request)
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {

        bookCopyService.delete(id);

        return ResponseEntity.noContent().build();
    }
}