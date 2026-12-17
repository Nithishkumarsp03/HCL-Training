
package com.get.library.service;

import com.get.library.model.Book;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(3);

    public BookService() {
        books.put(1L, new Book(1L, "Clean Code",
                "Robert C. Martin", "9780132350884", true));

        books.put(2L, new Book(2L, "Effective Java",
                "Joshua Bloch", "9780134685991", true));

        books.put(3L, new Book(3L, "The Pragmatic Programmer",
                "Andrew Hunt", "9780135957059", false));
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public Optional<Book> getBookById(Long id) {
        return Optional.ofNullable(books.get(id));
    }

    public Book createBook(Book book) {
        long id = idGenerator.incrementAndGet();
        book.setId(id);
        books.put(id, book);
        return book;
    }

    public Optional<Book> updateBook(Long id, Book updatedBook) {
        if (!books.containsKey(id)) {
            return Optional.empty();
        }

        updatedBook.setId(id);
        books.put(id, updatedBook);
        return Optional.of(updatedBook);
    }

    public Optional<Book> patchBook(Long id, Map<String, Object> updates) {
        Book book = books.get(id);

        if (book == null) {
            return Optional.empty();
        }

        updates.forEach((key, value) -> {
            switch (key) {
                case "title" -> book.setTitle((String) value);
                case "author" -> book.setAuthor((String) value);
                case "isbn" -> book.setIsbn((String) value);
                case "available" -> {
                    if (value instanceof Boolean available) {
                        book.setAvailable(available);
                    }
                }
                default -> throw new IllegalArgumentException(
                        "Unsupported field: " + key);
            }
        });

        return Optional.of(book);
    }

    public boolean deleteBook(Long id) {
        return books.remove(id) != null;
    }
}
