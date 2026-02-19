// ===============================
// Patron.java
// ===============================
package com.rajveer.library.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Patron {

    private final String id;
    private String name;
    private String email;
    private final List<Loan> borrowingHistory = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();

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
    public List<Reservation> getReservations() { return reservations; }

    public void addLoan(Loan loan) {
        borrowingHistory.add(loan);
    }

    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    // Observer callback
    public void notifyBookAvailable(Book book) {
        System.out.println("[NOTIFICATION] Book available for " + name + ": " + book.getTitle());
    }
}