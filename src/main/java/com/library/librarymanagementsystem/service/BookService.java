package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.dto.request.BookRequest;
import com.library.librarymanagementsystem.dto.response.BookResponse;

import java.util.List;

public interface BookService {

    BookResponse create(BookRequest request);

    List<BookResponse> findAll();

    BookResponse findById(Long id);

    BookResponse update(Long id, BookRequest request);

    void delete(Long id);
}