package com.get.books.service;

import com.get.books.entity.Book;
import com.get.books.repository.BookRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public Page<Book> getBooks(int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy).ascending()
        );

        return repository.findAll(pageable);
    }

    public Page<Book> search(String title, int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("title").ascending()
        );

        return repository.findByTitleContainingIgnoreCase(
                title,
                pageable
        );
    }

    @Transactional(readOnly = true)
    public Book getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }
}