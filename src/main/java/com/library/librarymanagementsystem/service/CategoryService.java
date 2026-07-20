package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.dto.request.CategoryRequest;
import com.library.librarymanagementsystem.dto.response.CategoryResponse;

import java.util.List;

public interface CategoryService {

    CategoryResponse create(CategoryRequest request);

    List<CategoryResponse> findAll();

    CategoryResponse findById(Long id);

    CategoryResponse update(Long id, CategoryRequest request);

    void delete(Long id);
}