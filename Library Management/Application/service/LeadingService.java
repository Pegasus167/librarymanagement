package com.rajveer.library.application.service;

import com.rajveer.library.domain.model.Book;
import com.rajveer.library.domain.model.Loan;
import com.rajveer.library.domain.model.Patron;
import com.rajveer.library.domain.repository.BookRepository;
import com.rajveer.library.domain.repository.LoanRepository;
import com.rajveer.library.domain.repository.PatronRepository;

import java.util.UUID;

public class LendingService {

    private final BookRepository bookRepo;
    private final PatronRepository patronRepo;
    private final LoanRepository loanRepo;

    public LendingService(BookRepository bookRepo,
                          PatronRepository patronRepo,
                          LoanRepository loanRepo) {
        this.bookRepo = bookRepo;
        this.patronRepo = patronRepo;
        this.loanRepo = loanRepo;
    }

    public Loan checkout(String isbn, String patronId) {
        Book book = bookRepo.findByIsbn(isbn)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (!book.isAvailable())
            throw new RuntimeException("Book unavailable");

        Patron patron = patronRepo.findById(patronId)
                .orElseThrow(() -> new RuntimeException("Patron not found"));

        book.setAvailable(false);

        Loan loan = new Loan(UUID.randomUUID().toString(), book, patron);
        loanRepo.save(loan);
        patron.addLoan(loan);

        return loan;
    }

    public void returnBook(String loanId) {
        Loan loan = loanRepo.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        loan.markReturned();
    }
}
