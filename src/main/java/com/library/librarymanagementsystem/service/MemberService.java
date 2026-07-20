package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.dto.request.MemberRequest;
import com.library.librarymanagementsystem.dto.response.MemberResponse;

import java.util.List;

public interface MemberService {

    MemberResponse create(MemberRequest request);

    List<MemberResponse> findAll();

    MemberResponse findById(Long id);

    MemberResponse update(Long id, MemberRequest request);

    void delete(Long id);

}