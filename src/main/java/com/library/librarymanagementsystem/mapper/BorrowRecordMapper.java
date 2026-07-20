package com.library.librarymanagementsystem.mapper;

import com.library.librarymanagementsystem.dto.response.BorrowResponse;
import com.library.librarymanagementsystem.entity.BorrowRecord;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BorrowRecordMapper {


    @Mapping(target = "memberId", source = "member.id")
    @Mapping(target = "memberName", source = "member.name")

    @Mapping(target = "bookCopyId", source = "bookCopy.id")
    @Mapping(target = "barcode", source = "bookCopy.barcode")

    @Mapping(target = "bookId", source = "bookCopy.book.id")
    @Mapping(target = "bookTitle", source = "bookCopy.book.title")

    BorrowResponse toResponse(BorrowRecord borrowRecord);

}