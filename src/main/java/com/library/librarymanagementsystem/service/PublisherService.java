package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.dto.request.PublisherRequest;
import com.library.librarymanagementsystem.dto.response.PublisherResponse;

import java.util.List;

public interface PublisherService {

    PublisherResponse create(PublisherRequest request);

    List<PublisherResponse> findAll();

    PublisherResponse findById(Long id);

    PublisherResponse update(Long id, PublisherRequest request);

    void delete(Long id);
}