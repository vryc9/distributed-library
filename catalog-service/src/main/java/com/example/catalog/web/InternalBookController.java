package com.example.catalog.web;

import com.example.catalog.application.BookApplicationService;
import com.example.catalog.domain.Book;
import com.example.catalog.web.dto.AvailabilityResponse;
import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Endpoint réservé à la communication inter-services.
// Non exposé via l'API Gateway — accès réseau interne uniquement.
@RestController
@RequestMapping("/internal/books")
@Hidden
public class InternalBookController {

    private final BookApplicationService bookService;

    public InternalBookController(BookApplicationService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/{bookId}/availability")
    public AvailabilityResponse getAvailability(@PathVariable Long bookId) {
        Book book = bookService.getBookById(bookId);
        return new AvailabilityResponse(book.getId(), book.getTitle(), book.isAvailable(), book.getStock());
    }
}
