package com.rajveer.library.application.service;

import com.rajveer.library.domain.model.Book;
import com.rajveer.library.domain.model.Patron;
import com.rajveer.library.domain.repository.BookRepository;
import com.rajveer.library.domain.service.RecommendationStrategy;

import java.util.List;

public class RecommendationService {

    private final BookRepository bookRepo;
    private final RecommendationStrategy strategy;

    public RecommendationService(BookRepository bookRepo,
                                 RecommendationStrategy strategy) {
        this.bookRepo = bookRepo;
        this.strategy = strategy;
    }

    public List<Book> recommend(Patron patron) {
        return strategy.recommend(patron, bookRepo.findAll());
    }
}
