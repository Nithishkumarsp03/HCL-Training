
package com.get.books.service;

import com.get.books.dto.BookRequest;
import com.get.books.entity.Book;
import com.get.books.repository.BookRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public Book createBook(BookRequest request) {
        return repository.save(
                new Book(request.title(), request.author())
        );
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public void deleteBook(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Book not found");
        }
        repository.deleteById(id);
    }
}
