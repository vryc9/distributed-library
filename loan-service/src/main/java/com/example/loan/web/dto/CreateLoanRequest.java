package com.example.loan.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateLoanRequest(
        @NotNull(message = "L'identifiant du livre est obligatoire") Long bookId,
        @NotBlank(message = "L'identifiant de l'étudiant est obligatoire") String studentId
) {}
