package com.library.librarymanagementsystem.mapper;

import com.library.librarymanagementsystem.dto.response.BookResponse;
import com.library.librarymanagementsystem.entity.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookMapper {

    @Mapping(target = "publisherId", source = "publisher.id")
    @Mapping(target = "publisherName", source = "publisher.name")
    @Mapping(target = "authorIds", expression = "java(book.getAuthors().stream().map(author -> author.getId()).collect(java.util.stream.Collectors.toSet()))")
    @Mapping(target = "authorNames", expression = "java(book.getAuthors().stream().map(author -> author.getName()).collect(java.util.stream.Collectors.toSet()))")
    @Mapping(target = "categoryIds", expression = "java(book.getCategories().stream().map(category -> category.getId()).collect(java.util.stream.Collectors.toSet()))")
    @Mapping(target = "categoryNames", expression = "java(book.getCategories().stream().map(category -> category.getName()).collect(java.util.stream.Collectors.toSet()))")
    BookResponse toResponse(Book book);
}