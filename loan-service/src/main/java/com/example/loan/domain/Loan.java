package com.example.loan.domain;

import java.time.LocalDate;

public class Loan {

    private final Long id;
    private final Long bookId;
    // Dénormalisation : le titre est stocké localement lors de la création du prêt.
    // Chaque service est autonome — loan-service ne rappelle pas catalog-service pour afficher un prêt.
    private final String bookTitle;
    private final String studentId;
    private final LocalDate loanDate;
    private LocalDate returnedAt;

    public Loan(Long id, Long bookId, String bookTitle, String studentId, LocalDate loanDate, LocalDate returnedAt) {
        this.id = id;
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.studentId = studentId;
        this.loanDate = loanDate;
        this.returnedAt = returnedAt;
    }

    public Long getId() { return id; }
    public Long getBookId() { return bookId; }
    public String getBookTitle() { return bookTitle; }
    public String getStudentId() { return studentId; }
    public LocalDate getLoanDate() { return loanDate; }
    public LocalDate getReturnedAt() { return returnedAt; }

    public boolean isReturned() {
        return returnedAt != null;
    }

    public void markAsReturned(LocalDate returnedDate) {
        if (isReturned()) {
            throw new BusinessException("Ce prêt a déjà été retourné.");
        }
        this.returnedAt = returnedDate;
    }
}
