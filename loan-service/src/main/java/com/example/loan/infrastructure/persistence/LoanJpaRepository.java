package com.example.loan.infrastructure.persistence;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanJpaRepository extends JpaRepository<LoanJpaEntity, Long> {

    int countByBookIdAndReturnedAtIsNull(Long bookId);

    boolean existsByBookIdAndStudentIdAndReturnedAtIsNull(Long bookId, String studentId);

    List<LoanJpaEntity> findByStudentIdOrderByLoanDateDesc(String studentId);
}
