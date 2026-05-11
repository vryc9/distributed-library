package com.example.catalog.web.dto;

// Contrat interne exposé à loan-service uniquement via /internal/books/{bookId}/availability.
// Ne pas exposer via l'API Gateway.
public record AvailabilityResponse(Long bookId, String title, boolean available, int stock) {}
