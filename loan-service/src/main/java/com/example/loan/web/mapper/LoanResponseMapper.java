package com.example.loan.web.mapper;

import com.example.loan.application.LoanView;
import com.example.loan.web.dto.LoanResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LoanResponseMapper {
    LoanResponse toResponse(LoanView loan);
}
