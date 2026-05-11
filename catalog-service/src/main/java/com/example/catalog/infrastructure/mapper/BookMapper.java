package com.example.catalog.infrastructure.mapper;

import com.example.catalog.domain.Book;
import com.example.catalog.infrastructure.persistence.BookJpaEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {
    Book toDomain(BookJpaEntity entity);
    BookJpaEntity toEntity(Book book);
}
