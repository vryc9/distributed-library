package com.example.loan.web;

import com.example.loan.application.LoanApplicationService;
import com.example.loan.web.dto.CreateLoanRequest;
import com.example.loan.web.dto.LoanResponse;
import com.example.loan.web.mapper.LoanResponseMapper;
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
@Tag(name = "Loans")
public class LoanController {

    private final LoanApplicationService loanService;
    private final LoanResponseMapper responseMapper;

    public LoanController(LoanApplicationService loanService, LoanResponseMapper responseMapper) {
        this.loanService = loanService;
        this.responseMapper = responseMapper;
    }

    @PostMapping("/api/loans")
    @ResponseStatus(HttpStatus.CREATED)
    public LoanResponse createLoan(@Valid @RequestBody CreateLoanRequest request) {
        return responseMapper.toResponse(loanService.createLoan(request.bookId(), request.studentId()));
    }

    @PostMapping("/api/loans/{loanId}/return")
    public LoanResponse returnLoan(@PathVariable Long loanId) {
        return responseMapper.toResponse(loanService.returnLoan(loanId));
    }

    @GetMapping("/api/students/{studentId}/loans")
    public List<LoanResponse> getStudentLoans(@PathVariable String studentId) {
        return loanService.getLoansByStudent(studentId).stream()
                .map(responseMapper::toResponse)
                .toList();
    }
}
