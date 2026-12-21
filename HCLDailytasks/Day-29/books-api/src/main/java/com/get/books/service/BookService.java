package com.get.books.service;

import com.get.books.dto.BookRequest;
import com.get.books.dto.BookResponse;
import com.get.books.model.Author;
import com.get.books.model.Book;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final Map<Long, Book> books = new HashMap<>();
    private final Map<Long, Author> authors = new HashMap<>();
    private final AtomicLong bookId = new AtomicLong(3);

    public BookService() {
        authors.put(1L, new Author(1L, "Robert Martin"));
        authors.put(2L, new Author(2L, "James Clear"));

        books.put(1L, new Book(1L, "Clean Code", "1", 500));
        books.put(2L, new Book(2L, "Atomic Habits", "2", 400));
    }

    public List<BookResponse> getAll() {
        return books.values().stream().map(this::map).toList();
    }

    public BookResponse getById(Long id) {
        return map(find(id));
    }

    public BookResponse create(BookRequest request) {
        Long id = bookId.incrementAndGet();

        Book book = new Book(
                id,
                request.title(),
                request.authorId(),
                request.price()
        );

        books.put(id, book);
        return map(book);
    }

    public BookResponse patch(Long id, BookRequest request) {
        Book old = find(id);

        Book updated = new Book(
                id,
                request.title() != null ? request.title() : old.title(),
                request.authorId() != null ? request.authorId() : old.authorId(),
                request.price() != null ? request.price() : old.price()
        );

        books.put(id, updated);
        return map(updated);
    }

    public List<BookResponse> getAuthorBooks(Long authorId) {
        if (!authors.containsKey(authorId)) {
            throw new NoSuchElementException("Author not found");
        }

        return books.values().stream()
                .filter(book -> book.authorId().equals(authorId.toString()))
                .map(this::map)
                .toList();
    }

    private Book find(Long id) {
        Book book = books.get(id);
        if (book == null) throw new NoSuchElementException("Book not found");
        return book;
    }

    private BookResponse map(Book book) {
        return new BookResponse(
                book.id(), book.title(), book.authorId(), book.price()
        );
    }
}