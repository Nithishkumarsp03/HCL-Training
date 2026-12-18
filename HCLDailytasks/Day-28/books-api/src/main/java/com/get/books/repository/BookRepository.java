
package com.get.books.repository;

import com.get.books.model.Book;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class BookRepository {

    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public BookRepository() {
        save(new Book(null, "Clean Code", "Robert C. Martin",
                "9780132350884", 650.0));

        save(new Book(null, "Effective Java", "Joshua Bloch",
                "9780134685991", 750.0));

        save(new Book(null, "The Pragmatic Programmer", "Andrew Hunt",
                "9780135957059", 850.0));
    }

    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }

    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(books.get(id));
    }

    public Book save(Book book) {
        if (book.getId() == null) {
            book.setId(idGenerator.incrementAndGet());
        }

        books.put(book.getId(), book);
        return book;
    }

    public boolean deleteById(Long id) {
        return books.remove(id) != null;
    }
}
