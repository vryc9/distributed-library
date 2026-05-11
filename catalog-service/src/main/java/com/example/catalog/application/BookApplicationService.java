package com.example.catalog.application;

import com.example.catalog.domain.Book;
import com.example.catalog.domain.ResourceNotFoundException;
import com.example.catalog.infrastructure.mapper.BookMapper;
import com.example.catalog.infrastructure.persistence.BookJpaEntity;
import com.example.catalog.infrastructure.persistence.BookJpaRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BookApplicationService {

    private final BookJpaRepository bookRepository;
    private final BookMapper bookMapper;

    public BookApplicationService(BookJpaRepository bookRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    public Book createBook(String title, String author, int stock) {
        BookJpaEntity entity = new BookJpaEntity();
        entity.setTitle(title);
        entity.setAuthor(author);
        entity.setStock(stock);
        return bookMapper.toDomain(bookRepository.save(entity));
    }

    @Transactional(readOnly = true)
    public List<Book> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(bookMapper::toDomain)
                .toList();
    }

    @Transactional(readOnly = true)
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .map(bookMapper::toDomain)
                .orElseThrow(() -> new ResourceNotFoundException("Livre introuvable : " + id));
    }
}
