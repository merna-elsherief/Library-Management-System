package com.library.librarymanagementsystem.service.impl;


import com.library.librarymanagementsystem.dto.request.BorrowRequest;
import com.library.librarymanagementsystem.dto.response.BorrowResponse;
import com.library.librarymanagementsystem.entity.BookCopy;
import com.library.librarymanagementsystem.entity.BorrowRecord;
import com.library.librarymanagementsystem.entity.Member;
import com.library.librarymanagementsystem.entity.enums.BookCopyStatus;
import com.library.librarymanagementsystem.entity.enums.BorrowStatus;
import com.library.librarymanagementsystem.exception.BookAlreadyReturnedException;
import com.library.librarymanagementsystem.exception.BookCopyNotAvailableException;
import com.library.librarymanagementsystem.exception.ResourceNotFoundException;
import com.library.librarymanagementsystem.mapper.BorrowRecordMapper;
import com.library.librarymanagementsystem.repository.BookCopyRepository;
import com.library.librarymanagementsystem.repository.BorrowRecordRepository;
import com.library.librarymanagementsystem.repository.MemberRepository;
import com.library.librarymanagementsystem.service.BorrowRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Transactional
public class BorrowRecordServiceImpl implements BorrowRecordService {


    private final BorrowRecordRepository borrowRecordRepository;

    private final MemberRepository memberRepository;

    private final BookCopyRepository bookCopyRepository;

    private final BorrowRecordMapper borrowRecordMapper;



    @Override
    public BorrowResponse borrow(BorrowRequest request) {


        Member member =
                memberRepository.findByIdAndDeletedAtIsNull(
                                request.memberId()
                        )
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Member not found with id: "
                                                + request.memberId()
                                )
                        );



        BookCopy bookCopy =
                bookCopyRepository.findByIdAndDeletedAtIsNull(
                                request.bookCopyId()
                        )
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Book copy not found with id: "
                                                + request.bookCopyId()
                                )
                        );



        if (bookCopy.getStatus() != BookCopyStatus.AVAILABLE) {

            throw new BookCopyNotAvailableException(
                    "Book copy with id "
                            + bookCopy.getId()
                            + " is not available"
            );
        }




        BorrowRecord borrowRecord =
                BorrowRecord.builder()
                        .member(member)
                        .bookCopy(bookCopy)
                        .borrowDate(LocalDateTime.now())
                        .dueDate(request.dueDate())
                        .status(BorrowStatus.BORROWED)
                        .build();



        bookCopy.setStatus(BookCopyStatus.BORROWED);

        bookCopyRepository.save(bookCopy);



        BorrowRecord savedRecord =
                borrowRecordRepository.save(borrowRecord);



        return borrowRecordMapper.toResponse(savedRecord);
    }




    @Override
    public BorrowResponse returnBook(Long id) {


        BorrowRecord borrowRecord =
                borrowRecordRepository.findBorrowRecordById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Borrow record not found with id: "
                                                + id
                                )
                        );



        if (borrowRecord.getStatus() == BorrowStatus.RETURNED) {

            throw new BookAlreadyReturnedException(
                    "Book with borrow record id "
                            + id
                            + " already returned"
            );
        }



        borrowRecord.setReturnDate(
                LocalDateTime.now()
        );


        borrowRecord.setStatus(
                BorrowStatus.RETURNED
        );



        BookCopy bookCopy =
                borrowRecord.getBookCopy();



        bookCopy.setStatus(
                BookCopyStatus.AVAILABLE
        );



        bookCopyRepository.save(bookCopy);



        BorrowRecord updatedRecord =
                borrowRecordRepository.save(borrowRecord);



        return borrowRecordMapper.toResponse(updatedRecord);
    }





    @Override
    @Transactional(readOnly = true)
    public List<BorrowResponse> findAll() {

        return borrowRecordRepository.findAll()
                .stream()
                .map(borrowRecordMapper::toResponse)
                .collect(Collectors.toList());
    }




    @Override
    @Transactional(readOnly = true)
    public BorrowResponse findById(Long id) {


        BorrowRecord borrowRecord =
                borrowRecordRepository.findBorrowRecordById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Borrow record not found with id: "
                                                + id
                                )
                        );


        return borrowRecordMapper.toResponse(borrowRecord);
    }




    @Override
    @Transactional(readOnly = true)
    public List<BorrowResponse> findByMember(Long memberId) {


        return borrowRecordRepository.findAllByMemberId(memberId)
                .stream()
                .map(borrowRecordMapper::toResponse)
                .collect(Collectors.toList());
    }

}