package com.rajveer.library.domain.service;

import com.rajveer.library.domain.model.Book;
import com.rajveer.library.domain.model.Patron;

public interface NotificationService {
    void notifyBookAvailable(Patron patron, Book book);
    void notifyCheckout(Patron patron, Book book);
    void notifyReturn(Patron patron, Book book);
}
