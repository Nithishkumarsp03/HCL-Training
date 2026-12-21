package com.get.books.dto;

public record BookRequest(
        String title,
        String authorId,
        Double price
) {}