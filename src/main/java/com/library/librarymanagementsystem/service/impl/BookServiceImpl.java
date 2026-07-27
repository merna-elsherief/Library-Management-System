package com.library.librarymanagementsystem.service.impl;

import com.library.librarymanagementsystem.dto.request.BookRequest;
import com.library.librarymanagementsystem.dto.response.BookResponse;
import com.library.librarymanagementsystem.entity.Author;
import com.library.librarymanagementsystem.entity.Book;
import com.library.librarymanagementsystem.entity.Category;
import com.library.librarymanagementsystem.entity.Publisher;
import com.library.librarymanagementsystem.exception.DuplicateResourceException;
import com.library.librarymanagementsystem.exception.ResourceNotFoundException;
import com.library.librarymanagementsystem.mapper.BookMapper;
import com.library.librarymanagementsystem.repository.AuthorRepository;
import com.library.librarymanagementsystem.repository.BookRepository;
import com.library.librarymanagementsystem.repository.CategoryRepository;
import com.library.librarymanagementsystem.repository.PublisherRepository;
import com.library.librarymanagementsystem.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final PublisherRepository publisherRepository;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;
    private final BookMapper bookMapper;


    @Override
    public BookResponse create(BookRequest request) {

        if (bookRepository.existsByIsbnAndDeletedAtIsNull(request.isbn())) {
            throw new DuplicateResourceException(
                    "Book with ISBN " + request.isbn() + " already exists"
            );
        }


        Publisher publisher = publisherRepository.findById(request.publisherId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Publisher not found with id: " + request.publisherId()
                        )
                );


        Set<Author> authors = getAuthors(request.authorIds());

        Set<Category> categories = getCategories(request.categoryIds());


        Book book = Book.builder()
                .isbn(request.isbn())
                .title(request.title())
                .edition(request.edition())
                .summary(request.summary())
                .language(request.language())
                .publicationYear(request.publicationYear())
                .coverImageUrl(request.coverImageUrl())
                .publisher(publisher)
                .authors(authors)
                .categories(categories)
                .build();


        Book savedBook = bookRepository.save(book);

        return bookMapper.toResponse(savedBook);
    }


    @Override
    public List<BookResponse> findAll() {

        return bookRepository.findAllByDeletedAtIsNull()
                .stream()
                .map(bookMapper::toResponse)
                .collect(Collectors.toList());
    }


    @Override
    public BookResponse findById(Long id) {

        Book book = getBook(id);

        return bookMapper.toResponse(book);
    }


    @Override
    public BookResponse update(Long id, BookRequest request) {

        Book book = getBook(id);


        if (!book.getIsbn().equals(request.isbn())
                && bookRepository.existsByIsbnAndDeletedAtIsNull(request.isbn())) {

            throw new DuplicateResourceException(
                    "Book with ISBN " + request.isbn() + " already exists"
            );
        }


        Publisher publisher = publisherRepository.findById(request.publisherId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Publisher not found with id: "
                                        + request.publisherId()
                        )
                );


        book.setIsbn(request.isbn());
        book.setTitle(request.title());
        book.setEdition(request.edition());
        book.setSummary(request.summary());
        book.setLanguage(request.language());
        book.setPublicationYear(request.publicationYear());
        book.setCoverImageUrl(request.coverImageUrl());
        book.setPublisher(publisher);
        book.setAuthors(getAuthors(request.authorIds()));
        book.setCategories(getCategories(request.categoryIds()));


        Book updatedBook = bookRepository.save(book);

        return bookMapper.toResponse(updatedBook);
    }


    @Override
    public void delete(Long id) {

        Book book = getBook(id);

        book.setDeletedAt(LocalDateTime.now());

        bookRepository.save(book);
    }


    private Book getBook(Long id) {

        return bookRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Book not found with id: " + id
                        )
                );
    }


    private Set<Author> getAuthors(Set<Long> authorIds) {

        Set<Author> authors = new HashSet<>();

        if (authorIds != null && !authorIds.isEmpty()) {

            authors.addAll(
                    authorRepository.findAllById(authorIds)
            );

            if (authors.size() != authorIds.size()) {
                throw new ResourceNotFoundException(
                        "One or more authors were not found"
                );
            }
        }

        return authors;
    }


    private Set<Category> getCategories(Set<Long> categoryIds) {

        Set<Category> categories = new HashSet<>();

        if (categoryIds != null && !categoryIds.isEmpty()) {

            categories.addAll(
                    categoryRepository.findAllById(categoryIds)
            );

            if (categories.size() != categoryIds.size()) {
                throw new ResourceNotFoundException(
                        "One or more categories were not found"
                );
            }
        }

        return categories;
    }
}