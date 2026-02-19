package com.rajveer.library.infrastructure.repository;

import com.rajveer.library.domain.model.Book;
import com.rajveer.library.domain.repository.BookRepository;

import java.util.*;

public class InMemoryBookRepository implements BookRepository {

    private final Map<String, Book> store = new HashMap<>();

    public void save(Book book) { store.put(book.getIsbn(), book); }

    public Optional<Book> findByIsbn(String isbn) {
        return Optional.ofNullable(store.get(isbn));
    }

    public List<Book> findAll() { return new ArrayList<>(store.values()); }

    public void deleteByIsbn(String isbn) { store.remove(isbn); }
}
