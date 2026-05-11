package com.example.loan.infrastructure.mapper;

import com.example.loan.domain.Loan;
import com.example.loan.infrastructure.persistence.LoanJpaEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LoanMapper {
    Loan toDomain(LoanJpaEntity entity);
    LoanJpaEntity toEntity(Loan loan);
}
