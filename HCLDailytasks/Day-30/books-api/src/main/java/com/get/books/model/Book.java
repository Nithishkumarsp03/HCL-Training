package com.get.books.model;

public record Book(
        Long id,
        String title,
        String authorEmail,
        String isbn,
        Double price
) {}