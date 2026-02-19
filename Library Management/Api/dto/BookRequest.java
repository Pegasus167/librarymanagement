package com.rajveer.library.api.dto;

public record BookRequest(String isbn, String title, String author, int publicationYear) {}