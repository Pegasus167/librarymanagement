package com.rajveer.library.domain.repository;

import com.rajveer.library.domain.model.Patron;
import java.util.List;
import java.util.Optional;

public interface PatronRepository {
    void save(Patron patron);
    Optional<Patron> findById(String id);
    List<Patron> findAll();
}