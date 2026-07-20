package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.dto.request.BookCopyRequest;
import com.library.librarymanagementsystem.dto.response.BookCopyResponse;

import java.util.List;

public interface BookCopyService {

    BookCopyResponse create(BookCopyRequest request);

    List<BookCopyResponse> findAll();

    BookCopyResponse findById(Long id);

    BookCopyResponse update(Long id, BookCopyRequest request);

    void delete(Long id);
}