package com.library.librarymanagementsystem.controller;


import com.library.librarymanagementsystem.dto.request.BorrowRequest;
import com.library.librarymanagementsystem.dto.response.BorrowResponse;
import com.library.librarymanagementsystem.service.BorrowRecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/borrow-records")
@RequiredArgsConstructor
public class BorrowRecordController {


    private final BorrowRecordService borrowRecordService;



    @PostMapping
    public ResponseEntity<BorrowResponse> borrow(
            @Valid @RequestBody BorrowRequest request
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        borrowRecordService.borrow(request)
                );
    }





    @PutMapping("/{id}/return")
    public ResponseEntity<BorrowResponse> returnBook(
            @PathVariable Long id
    ) {

        return ResponseEntity
                .ok(
                        borrowRecordService.returnBook(id)
                );
    }





    @GetMapping
    public ResponseEntity<List<BorrowResponse>> findAll() {


        return ResponseEntity
                .ok(
                        borrowRecordService.findAll()
                );
    }





    @GetMapping("/{id}")
    public ResponseEntity<BorrowResponse> findById(
            @PathVariable Long id
    ) {


        return ResponseEntity
                .ok(
                        borrowRecordService.findById(id)
                );
    }





    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<BorrowResponse>> findByMember(
            @PathVariable Long memberId
    ) {


        return ResponseEntity
                .ok(
                        borrowRecordService.findByMember(memberId)
                );
    }

}