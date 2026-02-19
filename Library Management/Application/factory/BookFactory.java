package com.rajveer.library.application.factory;

import com.rajveer.library.domain.model.Book;

public class BookFactory {

    public static Book create(String isbn, String title, String author, int year) {
        return new Book(isbn, title, author, year);
    }
}
