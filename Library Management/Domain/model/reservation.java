// ===============================
import java.util.ArrayList;
import java.util.List;

public class Patron {
    private final String id;
    private String name;
    private String email;
    private final List<Loan> borrowingHistory = new ArrayList<>();

    public Patron(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Loan> getBorrowingHistory() { return borrowingHistory; }
}

// Loan
package com.rajveer.library.domain.model;

import java.time.LocalDate;

public class Loan {
    private final String loanId;
    private final Book book;
    private final Patron patron;
    private final LocalDate checkoutDate;
    private LocalDate returnDate;

    public Loan(String loanId, Book book, Patron patron) {
        this.loanId = loanId;
        this.book = book;
        this.patron = patron;
        this.checkoutDate = LocalDate.now();
    }

    public String getLoanId() { return loanId; }
    public Book getBook() { return book; }
    public Patron getPatron() { return patron; }
    public LocalDate getCheckoutDate() { return checkoutDate; }
    public LocalDate getReturnDate() { return returnDate; }

    public void markReturned() {
        this.returnDate = LocalDate.now();
        book.setAvailable(true);
    }

    public boolean isReturned() { return returnDate != null; }
}