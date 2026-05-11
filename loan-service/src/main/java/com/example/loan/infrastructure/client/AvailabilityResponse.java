package com.example.loan.infrastructure.client;

// Miroir du contrat exposé par catalog-service via /internal/books/{bookId}/availability.
// Ce record est la représentation locale du contrat — chaque service possède sa copie.
public record AvailabilityResponse(Long bookId, String title, boolean available, int stock) {}
