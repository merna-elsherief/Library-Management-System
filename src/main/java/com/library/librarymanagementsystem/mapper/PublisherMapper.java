package com.library.librarymanagementsystem.mapper;

import com.library.librarymanagementsystem.dto.response.PublisherResponse;
import com.library.librarymanagementsystem.entity.Publisher;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PublisherMapper {

    PublisherResponse toResponse(Publisher publisher);

}