package com.example.catalog.web.mapper;

import com.example.catalog.domain.Book;
import com.example.catalog.web.dto.BookResponse;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-11T17:57:14+0200",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.2 (Homebrew)"
)
@Component
public class BookResponseMapperImpl implements BookResponseMapper {

    @Override
    public BookResponse toResponse(Book book) {
        if ( book == null ) {
            return null;
        }

        Long id = null;
        String title = null;
        String author = null;
        int stock = 0;

        id = book.getId();
        title = book.getTitle();
        author = book.getAuthor();
        stock = book.getStock();

        BookResponse bookResponse = new BookResponse( id, title, author, stock );

        return bookResponse;
    }
}
