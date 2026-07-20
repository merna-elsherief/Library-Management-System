package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.dto.request.BorrowRequest;
import com.library.librarymanagementsystem.dto.response.BorrowResponse;

import java.util.List;

public interface BorrowRecordService {


    BorrowResponse borrow(BorrowRequest request);


    BorrowResponse returnBook(Long borrowId);


    List<BorrowResponse> findAll();


    BorrowResponse findById(Long id);


    List<BorrowResponse> findByMember(Long memberId);

}