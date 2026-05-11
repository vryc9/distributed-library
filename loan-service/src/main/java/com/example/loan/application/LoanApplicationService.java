package com.example.loan.application;

import com.example.loan.domain.BusinessException;
import com.example.loan.domain.Loan;
import com.example.loan.domain.ResourceNotFoundException;
import com.example.loan.infrastructure.client.AvailabilityResponse;
import com.example.loan.infrastructure.client.CatalogClient;
import com.example.loan.infrastructure.mapper.LoanMapper;
import com.example.loan.infrastructure.persistence.LoanJpaEntity;
import com.example.loan.infrastructure.persistence.LoanJpaRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class LoanApplicationService {

    private final LoanJpaRepository loanRepository;
    private final CatalogClient catalogClient;
    private final LoanMapper loanMapper;

    public LoanApplicationService(
            LoanJpaRepository loanRepository,
            CatalogClient catalogClient,
            LoanMapper loanMapper) {
        this.loanRepository = loanRepository;
        this.catalogClient = catalogClient;
        this.loanMapper = loanMapper;
    }

    public LoanView createLoan(Long bookId, String studentId) {
        // Appel réseau vers catalog-service : point de couplage distribué.
        // Si catalog-service est indisponible, une FeignException est levée ici.
        AvailabilityResponse availability = catalogClient.getAvailability(bookId);

        // catalog-service nous dit si le stock est > 0
        if (!availability.available()) {
            throw new BusinessException("Aucun exemplaire disponible pour ce livre.");
        }

        // Vérification complémentaire locale : nombre de prêts actifs vs stock total
        int activeLoanCount = loanRepository.countByBookIdAndReturnedAtIsNull(bookId);
        if (activeLoanCount >= availability.stock()) {
            throw new BusinessException("Tous les exemplaires sont actuellement prêtés.");
        }

        if (loanRepository.existsByBookIdAndStudentIdAndReturnedAtIsNull(bookId, studentId)) {
            throw new BusinessException("Cet étudiant possède déjà un prêt actif pour ce livre.");
        }

        // Le titre est dénormalisé ici pour que loan-service soit autonome à la lecture
        Loan loan = new Loan(null, bookId, availability.title(), studentId, LocalDate.now(), null);
        LoanJpaEntity saved = loanRepository.save(loanMapper.toEntity(loan));

        return toView(saved);
    }

    public LoanView returnLoan(Long loanId) {
        LoanJpaEntity entity = loanRepository.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException("Prêt introuvable : " + loanId));

        Loan loan = loanMapper.toDomain(entity);
        loan.markAsReturned(LocalDate.now());

        entity.setReturnedAt(loan.getReturnedAt());
        return toView(loanRepository.save(entity));
    }

    @Transactional(readOnly = true)
    public List<LoanView> getLoansByStudent(String studentId) {
        return loanRepository.findByStudentIdOrderByLoanDateDesc(studentId)
                .stream()
                .map(this::toView)
                .toList();
    }

    private LoanView toView(LoanJpaEntity e) {
        return new LoanView(
                e.getId(),
                e.getBookId(),
                e.getBookTitle(),
                e.getStudentId(),
                e.getLoanDate(),
                e.getReturnedAt(),
                e.getReturnedAt() == null ? "ACTIVE" : "RETURNED"
        );
    }
}
