package com.library.librarymanagementsystem.service.impl;

import com.library.librarymanagementsystem.dto.request.PublisherRequest;
import com.library.librarymanagementsystem.dto.response.PublisherResponse;
import com.library.librarymanagementsystem.entity.Publisher;
import com.library.librarymanagementsystem.exception.ResourceNotFoundException;
import com.library.librarymanagementsystem.mapper.PublisherMapper;
import com.library.librarymanagementsystem.repository.PublisherRepository;
import com.library.librarymanagementsystem.service.PublisherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class PublisherServiceImpl implements PublisherService {

    private final PublisherRepository publisherRepository;
    private final PublisherMapper publisherMapper;


    @Override
    public PublisherResponse create(PublisherRequest request) {

        Publisher publisher = Publisher.builder()
                .name(request.name())
                .build();

        Publisher savedPublisher = publisherRepository.save(publisher);

        return publisherMapper.toResponse(savedPublisher);
    }


    @Override
    public List<PublisherResponse> findAll() {

        return publisherRepository.findAllByDeletedAtIsNull()
                .stream()
                .map(publisherMapper::toResponse)
                .collect(Collectors.toList());
    }


    @Override
    public PublisherResponse findById(Long id) {

        Publisher publisher = getPublisher(id);

        return publisherMapper.toResponse(publisher);
    }


    @Override
    public PublisherResponse update(Long id, PublisherRequest request) {

        Publisher publisher = getPublisher(id);

        publisher.setName(request.name());

        Publisher updatedPublisher = publisherRepository.save(publisher);

        return publisherMapper.toResponse(updatedPublisher);
    }


    @Override
    public void delete(Long id) {

        Publisher publisher = getPublisher(id);

        publisher.setDeletedAt(LocalDateTime.now());

        publisherRepository.save(publisher);
    }


    private Publisher getPublisher(Long id) {

        return publisherRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Publisher not found with id: " + id
                        )
                );
    }
}