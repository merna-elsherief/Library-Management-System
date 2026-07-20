package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.dto.request.PublisherRequest;
import com.library.librarymanagementsystem.dto.response.PublisherResponse;
import com.library.librarymanagementsystem.service.PublisherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/publishers")
@RequiredArgsConstructor
public class PublisherController {

    private final PublisherService publisherService;


    @PostMapping
    public ResponseEntity<PublisherResponse> create(
            @Valid @RequestBody PublisherRequest request
    ) {

        PublisherResponse response = publisherService.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    @GetMapping
    public ResponseEntity<List<PublisherResponse>> findAll() {

        return ResponseEntity.ok(
                publisherService.findAll()
        );
    }


    @GetMapping("/{id}")
    public ResponseEntity<PublisherResponse> findById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                publisherService.findById(id)
        );
    }


    @PutMapping("/{id}")
    public ResponseEntity<PublisherResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody PublisherRequest request
    ) {

        return ResponseEntity.ok(
                publisherService.update(id, request)
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {

        publisherService.delete(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}