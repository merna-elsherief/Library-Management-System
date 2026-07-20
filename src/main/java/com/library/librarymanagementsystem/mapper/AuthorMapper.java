package com.library.librarymanagementsystem.mapper;

import com.library.librarymanagementsystem.dto.response.AuthorResponse;
import com.library.librarymanagementsystem.entity.Author;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthorMapper {

    AuthorResponse toResponse(Author author);

}