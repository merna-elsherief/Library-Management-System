package com.library.librarymanagementsystem.service.impl;

import com.library.librarymanagementsystem.dto.request.CategoryRequest;
import com.library.librarymanagementsystem.dto.response.CategoryResponse;
import com.library.librarymanagementsystem.entity.Category;
import com.library.librarymanagementsystem.exception.ResourceNotFoundException;
import com.library.librarymanagementsystem.mapper.CategoryMapper;
import com.library.librarymanagementsystem.repository.CategoryRepository;
import com.library.librarymanagementsystem.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;


    @Override
    public CategoryResponse create(CategoryRequest request) {

        Category category = Category.builder()
                .name(request.name())
                .build();

        Category savedCategory = categoryRepository.save(category);

        return categoryMapper.toResponse(savedCategory);
    }


    @Override
    public List<CategoryResponse> findAll() {

        return categoryRepository.findAllByDeletedAtIsNull()
                .stream()
                .map(categoryMapper::toResponse)
                .collect(Collectors.toList());
    }


    @Override
    public CategoryResponse findById(Long id) {

        Category category = getCategory(id);

        return categoryMapper.toResponse(category);
    }


    @Override
    public CategoryResponse update(Long id, CategoryRequest request) {

        Category category = getCategory(id);

        category.setName(request.name());

        Category updatedCategory = categoryRepository.save(category);

        return categoryMapper.toResponse(updatedCategory);
    }


    @Override
    public void delete(Long id) {

        Category category = getCategory(id);

        category.setDeletedAt(LocalDateTime.now());

        categoryRepository.save(category);
    }


    private Category getCategory(Long id) {

        return categoryRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found with id: " + id
                        )
                );
    }
}