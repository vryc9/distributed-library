package com.example.loan.infrastructure.mapper;

import com.example.loan.domain.Loan;
import com.example.loan.infrastructure.persistence.LoanJpaEntity;
import java.time.LocalDate;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-11T17:58:50+0200",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.2 (Homebrew)"
)
@Component
public class LoanMapperImpl implements LoanMapper {

    @Override
    public Loan toDomain(LoanJpaEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Long id = null;
        Long bookId = null;
        String bookTitle = null;
        String studentId = null;
        LocalDate loanDate = null;
        LocalDate returnedAt = null;

        id = entity.getId();
        bookId = entity.getBookId();
        bookTitle = entity.getBookTitle();
        studentId = entity.getStudentId();
        loanDate = entity.getLoanDate();
        returnedAt = entity.getReturnedAt();

        Loan loan = new Loan( id, bookId, bookTitle, studentId, loanDate, returnedAt );

        return loan;
    }

    @Override
    public LoanJpaEntity toEntity(Loan loan) {
        if ( loan == null ) {
            return null;
        }

        LoanJpaEntity loanJpaEntity = new LoanJpaEntity();

        loanJpaEntity.setId( loan.getId() );
        loanJpaEntity.setBookId( loan.getBookId() );
        loanJpaEntity.setBookTitle( loan.getBookTitle() );
        loanJpaEntity.setStudentId( loan.getStudentId() );
        loanJpaEntity.setLoanDate( loan.getLoanDate() );
        loanJpaEntity.setReturnedAt( loan.getReturnedAt() );

        return loanJpaEntity;
    }
}
