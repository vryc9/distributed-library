package com.example.catalog.infrastructure.mapper;

import com.example.catalog.domain.Book;
import com.example.catalog.infrastructure.persistence.BookJpaEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-11T17:57:14+0200",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.2 (Homebrew)"
)
@Component
public class BookMapperImpl implements BookMapper {

    @Override
    public Book toDomain(BookJpaEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Long id = null;
        String title = null;
        String author = null;
        int stock = 0;

        id = entity.getId();
        title = entity.getTitle();
        author = entity.getAuthor();
        stock = entity.getStock();

        Book book = new Book( id, title, author, stock );

        return book;
    }

    @Override
    public BookJpaEntity toEntity(Book book) {
        if ( book == null ) {
            return null;
        }

        BookJpaEntity bookJpaEntity = new BookJpaEntity();

        bookJpaEntity.setId( book.getId() );
        bookJpaEntity.setTitle( book.getTitle() );
        bookJpaEntity.setAuthor( book.getAuthor() );
        bookJpaEntity.setStock( book.getStock() );

        return bookJpaEntity;
    }
}
