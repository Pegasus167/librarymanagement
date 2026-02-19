package com.rajveer.library.domain.service;

import com.rajveer.library.domain.model.Book;
import com.rajveer.library.domain.model.Patron;
import java.util.List;

public interface RecommendationStrategy {
    List<Book> recommend(Patron patron, List<Book> allBooks);
}