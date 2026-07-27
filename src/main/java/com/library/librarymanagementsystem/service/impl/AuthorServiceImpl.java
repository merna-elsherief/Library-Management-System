package com.library.librarymanagementsystem.service.impl;

import com.library.librarymanagementsystem.dto.request.AuthorRequest;
import com.library.librarymanagementsystem.dto.response.AuthorResponse;
import com.library.librarymanagementsystem.entity.Author;
import com.library.librarymanagementsystem.exception.ResourceNotFoundException;
import com.library.librarymanagementsystem.mapper.AuthorMapper;
import com.library.librarymanagementsystem.repository.AuthorRepository;
import com.library.librarymanagementsystem.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;


    @Override
    public AuthorResponse create(AuthorRequest request) {

        Author author = Author.builder()
                .name(request.name())
                .build();

        Author savedAuthor = authorRepository.save(author);

        return authorMapper.toResponse(savedAuthor);
    }


    @Override
    public List<AuthorResponse> findAll() {

        return authorRepository.findAllByDeletedAtIsNull()
                .stream()
                .map(authorMapper::toResponse)
                .collect(Collectors.toList());
    }


    @Override
    public AuthorResponse findById(Long id) {

        Author author = getAuthor(id);

        return authorMapper.toResponse(author);
    }


    @Override
    public AuthorResponse update(Long id, AuthorRequest request) {

        Author author = getAuthor(id);

        author.setName(request.name());

        Author updatedAuthor = authorRepository.save(author);

        return authorMapper.toResponse(updatedAuthor);
    }


    @Override
    public void delete(Long id) {

        Author author = getAuthor(id);

        author.setDeletedAt(LocalDateTime.now());

        authorRepository.save(author);
    }


    private Author getAuthor(Long id) {

        return authorRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Author not found with id: " + id
                        )
                );
    }
}