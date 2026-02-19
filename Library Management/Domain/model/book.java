// ===============================
// Book.java
// ===============================
package com.rajveer.library.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Book {

    private final String isbn;
    private String title;
    private String author;
    private int publicationYear;
    private boolean available = true;

    // Observers for reservation notifications (Observer Pattern ready)
    private final List<Patron> observers = new ArrayList<>();

    public Book(String isbn, String title, String author, int publicationYear) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public int getPublicationYear() { return publicationYear; }
    public void setPublicationYear(int publicationYear) { this.publicationYear = publicationYear; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) {
        this.available = available;
        if (available) notifyObservers();
    }

    // Observer helpers
    public void addObserver(Patron patron) {
        observers.add(patron);
    }

    private void notifyObservers() {
        for (Patron patron : observers) {
            patron.notifyBookAvailable(this);
        }
        observers.clear();
    }
}