package com.example.loan.web.mapper;

import com.example.loan.application.LoanView;
import com.example.loan.web.dto.LoanResponse;
import java.time.LocalDate;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-11T17:58:50+0200",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.2 (Homebrew)"
)
@Component
public class LoanResponseMapperImpl implements LoanResponseMapper {

    @Override
    public LoanResponse toResponse(LoanView loan) {
        if ( loan == null ) {
            return null;
        }

        Long id = null;
        Long bookId = null;
        String bookTitle = null;
        String studentId = null;
        LocalDate loanDate = null;
        LocalDate returnedAt = null;
        String status = null;

        id = loan.id();
        bookId = loan.bookId();
        bookTitle = loan.bookTitle();
        studentId = loan.studentId();
        loanDate = loan.loanDate();
        returnedAt = loan.returnedAt();
        status = loan.status();

        LoanResponse loanResponse = new LoanResponse( id, bookId, bookTitle, studentId, loanDate, returnedAt, status );

        return loanResponse;
    }
}
