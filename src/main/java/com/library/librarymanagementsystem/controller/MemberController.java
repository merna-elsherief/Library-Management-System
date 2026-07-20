package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.dto.request.MemberRequest;
import com.library.librarymanagementsystem.dto.response.MemberResponse;
import com.library.librarymanagementsystem.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;


    @PostMapping
    public ResponseEntity<MemberResponse> create(
            @Valid @RequestBody MemberRequest request
    ) {

        MemberResponse response = memberService.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    @GetMapping
    public ResponseEntity<List<MemberResponse>> findAll() {

        return ResponseEntity.ok(
                memberService.findAll()
        );
    }


    @GetMapping("/{id}")
    public ResponseEntity<MemberResponse> findById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                memberService.findById(id)
        );
    }


    @PutMapping("/{id}")
    public ResponseEntity<MemberResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody MemberRequest request
    ) {

        return ResponseEntity.ok(
                memberService.update(id, request)
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {

        memberService.delete(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}