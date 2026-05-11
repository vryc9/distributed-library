package com.example.loan.application;

import java.time.LocalDate;

public record LoanView(
        Long id,
        Long bookId,
        String bookTitle,
        String studentId,
        LocalDate loanDate,
        LocalDate returnedAt,
        String status
) {}
