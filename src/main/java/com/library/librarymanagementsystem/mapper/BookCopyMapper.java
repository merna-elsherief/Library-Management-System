package com.library.librarymanagementsystem.mapper;

import com.library.librarymanagementsystem.dto.response.BookCopyResponse;
import com.library.librarymanagementsystem.entity.BookCopy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookCopyMapper {

    @Mapping(target = "bookId", source = "book.id")
    @Mapping(target = "bookTitle", source = "book.title")
    BookCopyResponse toResponse(BookCopy bookCopy);

}