package com.rajveer.library.application.service;

import com.rajveer.library.domain.model.Patron;
import com.rajveer.library.domain.repository.PatronRepository;

public class PatronService {

    private final PatronRepository repository;

    public PatronService(PatronRepository repository) {
        this.repository = repository;
    }

    public void register(Patron patron) {
        repository.save(patron);
    }

    public Patron getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patron not found"));
    }
}
