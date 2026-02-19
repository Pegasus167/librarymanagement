// ===============================
// Loan.java
// ===============================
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

    public boolean isReturned() {
        return returnDate != null;
    }

    public void markReturned() {
        this.returnDate = LocalDate.now();
        book.setAvailable(true);
    }
}
