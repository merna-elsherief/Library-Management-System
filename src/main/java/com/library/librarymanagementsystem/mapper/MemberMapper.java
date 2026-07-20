package com.library.librarymanagementsystem.mapper;

import com.library.librarymanagementsystem.dto.response.MemberResponse;
import com.library.librarymanagementsystem.entity.Member;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MemberMapper {

    MemberResponse toResponse(Member member);

}