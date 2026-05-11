package com.example.catalog.web;

import com.example.catalog.application.BookApplicationService;
import com.example.catalog.web.dto.BookResponse;
import com.example.catalog.web.dto.CreateBookRequest;
import com.example.catalog.web.mapper.BookResponseMapper;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/books")
@Tag(name = "Books")
public class BookController {

    private final BookApplicationService bookService;
    private final BookResponseMapper responseMapper;

    public BookController(BookApplicationService bookService, BookResponseMapper responseMapper) {
        this.bookService = bookService;
        this.responseMapper = responseMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponse createBook(@Valid @RequestBody CreateBookRequest request) {
        return responseMapper.toResponse(
                bookService.createBook(request.title(), request.author(), request.stock()));
    }

    @GetMapping
    public List<BookResponse> getAllBooks() {
        return bookService.getAllBooks().stream().map(responseMapper::toResponse).toList();
    }

    @GetMapping("/{id}")
    public BookResponse getBookById(@PathVariable Long id) {
        return responseMapper.toResponse(bookService.getBookById(id));
    }
}
