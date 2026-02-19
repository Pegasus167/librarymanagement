package com.rajveer.library.application.service;

import com.rajveer.library.domain.model.Book;
import com.rajveer.library.domain.repository.BookRepository;

import java.util.List;
import java.util.stream.Collectors;

public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public void addBook(Book book) {
        repository.save(book);
    }

    public List<Book> search(String query) {
        return repository.findAll().stream()
                .filter(b -> b.getTitle().toLowerCase().contains(query.toLowerCase())
                        || b.getAuthor().toLowerCase().contains(query.toLowerCase())
                        || b.getIsbn().equals(query))
                .collect(Collectors.toList());
    }
}