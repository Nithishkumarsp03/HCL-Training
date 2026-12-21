package com.get.books.service;

import com.get.books.dto.BookRequest;
import com.get.books.dto.BookResponse;
import com.get.books.model.Book;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final Map<Long, Book> books = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    public BookResponse create(BookRequest request) {
        Long id = idGenerator.incrementAndGet();

        Book book = new Book(
                id,
                request.title(),
                request.authorEmail(),
                request.isbn(),
                request.price()
        );

        books.put(id, book);
        return map(book);
    }

    public List<BookResponse> getAll() {
        return books.values().stream()
                .map(this::map)
                .toList();
    }

    public BookResponse getById(Long id) {
        Book book = books.get(id);

        if (book == null) {
            throw new NoSuchElementException("Book not found");
        }

        return map(book);
    }

    private BookResponse map(Book book) {
        return new BookResponse(
                book.id(),
                book.title(),
                book.authorEmail(),
                book.isbn(),
                book.price()
        );
    }
}