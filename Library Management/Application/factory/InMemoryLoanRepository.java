package com.rajveer.library.infrastructure.repository;

import com.rajveer.library.domain.model.Loan;
import com.rajveer.library.domain.repository.LoanRepository;

import java.util.*;

public class InMemoryLoanRepository implements LoanRepository {

    private final Map<String, Loan> store = new HashMap<>();

    public void save(Loan loan) { store.put(loan.getLoanId(), loan); }

    public Optional<Loan> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<Loan> findAll() { return new ArrayList<>(store.values()); }
}
