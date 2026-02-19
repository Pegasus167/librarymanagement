package com.rajveer.library.application.service;

import com.rajveer.library.domain.model.Book;
import com.rajveer.library.domain.model.Patron;
import com.rajveer.library.domain.model.Reservation;
import com.rajveer.library.domain.repository.BookRepository;
import com.rajveer.library.domain.repository.PatronRepository;

import java.util.UUID;

public class ReservationService {

    private final BookRepository bookRepo;
    private final PatronRepository patronRepo;

    public ReservationService(BookRepository bookRepo, PatronRepository patronRepo) {
        this.bookRepo = bookRepo;
        this.patronRepo = patronRepo;
    }

    public Reservation reserve(String isbn, String patronId) {
        Book book = bookRepo.findByIsbn(isbn)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Patron patron = patronRepo.findById(patronId)
                .orElseThrow(() -> new RuntimeException("Patron not found"));

        return new Reservation(UUID.randomUUID().toString(), book, patron);
    }
}
