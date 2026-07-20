package com.library.librarymanagementsystem.mapper;

import com.library.librarymanagementsystem.dto.response.CategoryResponse;
import com.library.librarymanagementsystem.entity.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryResponse toResponse(Category category);

}