package com.rajveer.library.domain.repository;

import com.rajveer.library.domain.model.Loan;
import java.util.List;
import java.util.Optional;

public interface LoanRepository {
    void save(Loan loan);
    Optional<Loan> findById(String loanId);
    List<Loan> findAll();
}
