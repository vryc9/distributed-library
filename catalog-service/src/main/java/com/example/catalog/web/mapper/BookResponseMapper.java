package com.example.catalog.web.mapper;

import com.example.catalog.domain.Book;
import com.example.catalog.web.dto.BookResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookResponseMapper {
    BookResponse toResponse(Book book);
}
