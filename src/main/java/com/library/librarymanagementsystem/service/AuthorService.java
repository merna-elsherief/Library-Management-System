package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.dto.request.AuthorRequest;
import com.library.librarymanagementsystem.dto.response.AuthorResponse;

import java.util.List;

public interface AuthorService {

    AuthorResponse create(AuthorRequest request);

    List<AuthorResponse> findAll();

    AuthorResponse findById(Long id);

    AuthorResponse update(Long id, AuthorRequest request);

    void delete(Long id);
}