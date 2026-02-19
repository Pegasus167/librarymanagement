package com.rajveer.library.infrastructure.repository;

import com.rajveer.library.domain.model.Patron;
import com.rajveer.library.domain.repository.PatronRepository;

import java.util.*;

public class InMemoryPatronRepository implements PatronRepository {

    private final Map<String, Patron> store = new HashMap<>();

    public void save(Patron patron) { store.put(patron.getId(), patron); }

    public Optional<Patron> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<Patron> findAll() { return new ArrayList<>(store.values()); }
}
