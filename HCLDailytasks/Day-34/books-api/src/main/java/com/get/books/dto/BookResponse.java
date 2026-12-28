package com.get.books.dto;

public record BookResponse(
        Long id,
        String title,
        String author,
        Double price
) {}