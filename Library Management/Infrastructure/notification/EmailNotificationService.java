package com.rajveer.library.infrastructure.notification;

import com.rajveer.library.domain.model.Book;
import com.rajveer.library.domain.model.Patron;
import com.rajveer.library.domain.service.NotificationService;

public class EmailNotificationService implements NotificationService {

    public void notifyBookAvailable(Patron patron, Book book) {
        System.out.println("EMAIL: Book available -> " + book.getTitle());
    }

    public void notifyCheckout(Patron patron, Book book) {
        System.out.println("EMAIL: Checked out -> " + book.getTitle());
    }

    public void notifyReturn(Patron patron, Book book) {
        System.out.println("EMAIL: Returned -> " + book.getTitle());
    }
}
