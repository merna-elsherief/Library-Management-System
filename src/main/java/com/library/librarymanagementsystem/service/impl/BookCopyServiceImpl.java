package com.library.librarymanagementsystem.service.impl;

import com.library.librarymanagementsystem.dto.request.BookCopyRequest;
import com.library.librarymanagementsystem.dto.response.BookCopyResponse;
import com.library.librarymanagementsystem.entity.Book;
import com.library.librarymanagementsystem.entity.BookCopy;
import com.library.librarymanagementsystem.entity.enums.BookCopyStatus;
import com.library.librarymanagementsystem.exception.DuplicateResourceException;
import com.library.librarymanagementsystem.exception.ResourceNotFoundException;
import com.library.librarymanagementsystem.mapper.BookCopyMapper;
import com.library.librarymanagementsystem.repository.BookCopyRepository;
import com.library.librarymanagementsystem.repository.BookRepository;
import com.library.librarymanagementsystem.service.BookCopyService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BookCopyServiceImpl implements BookCopyService {


    private final BookCopyRepository bookCopyRepository;
    private final BookRepository bookRepository;
    private final BookCopyMapper bookCopyMapper;


    @Override
    public BookCopyResponse create(BookCopyRequest request) {


        if (bookCopyRepository.existsByBarcodeAndDeletedAtIsNull(request.barcode())) {

            throw new DuplicateResourceException(
                    "Book copy with barcode "
                            + request.barcode()
                            + " already exists"
            );
        }


        Book book = bookRepository.findByIdAndDeletedAtIsNull(request.bookId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Book not found with id: "
                                        + request.bookId()
                        )
                );


        BookCopy bookCopy = BookCopy.builder()
                .barcode(request.barcode())
                .status(BookCopyStatus.AVAILABLE)
                .book(book)
                .build();


        BookCopy savedBookCopy = bookCopyRepository.save(bookCopy);


        return bookCopyMapper.toResponse(savedBookCopy);
    }


    @Override
    public List<BookCopyResponse> findAll() {

        return bookCopyRepository.findAllByDeletedAtIsNull()
                .stream()
                .map(bookCopyMapper::toResponse)
                .collect(Collectors.toList());
    }


    @Override
    public BookCopyResponse findById(Long id) {

        BookCopy bookCopy =
                bookCopyRepository.findByIdAndDeletedAtIsNull(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Book copy not found with id: "
                                                + id
                                )
                        );


        return bookCopyMapper.toResponse(bookCopy);
    }


    @Override
    public BookCopyResponse update(Long id, BookCopyRequest request) {


        BookCopy bookCopy =
                bookCopyRepository.findByIdAndDeletedAtIsNull(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Book copy not found with id: "
                                                + id
                                )
                        );


        if (!bookCopy.getBarcode().equals(request.barcode())
                && bookCopyRepository.existsByBarcodeAndDeletedAtIsNull(request.barcode())) {

            throw new DuplicateResourceException(
                    "Book copy with barcode "
                            + request.barcode()
                            + " already exists"
            );
        }


        Book book = bookRepository.findByIdAndDeletedAtIsNull(request.bookId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Book not found with id: "
                                        + request.bookId()
                        )
                );


        bookCopy.setBarcode(request.barcode());
        bookCopy.setBook(book);


        BookCopy updatedBookCopy = bookCopyRepository.save(bookCopy);


        return bookCopyMapper.toResponse(updatedBookCopy);
    }


    @Override
    public void delete(Long id) {

        BookCopy bookCopy =
                bookCopyRepository.findByIdAndDeletedAtIsNull(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Book copy not found with id: "
                                                + id
                                )
                        );


        bookCopy.setDeletedAt(LocalDateTime.now());

        bookCopyRepository.save(bookCopy);
    }
}