package com.get.books.service;

import com.get.books.dto.*;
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

    private BookResponse map(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getPrice()
        );
    }

    @Transactional
    public BookResponse create(BookRequest request) {
        Book book = new Book(
                request.title(), request.author(), request.price()
        );
        return map(repository.save(book));
    }

    @Transactional(readOnly = true)
    public Page<BookResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable).map(this::map);
    }

    @Transactional(readOnly = true)
    public BookResponse getById(Long id) {
        return map(repository.findById(id)
                .orElseThrow(() ->
                        new java.util.NoSuchElementException("Book not found")));
    }

    @Transactional
    public BookResponse update(Long id, BookRequest request) {
        Book book = repository.findById(id)
                .orElseThrow(() ->
                        new java.util.NoSuchElementException("Book not found"));

        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setPrice(request.price());

        return map(repository.save(book));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new java.util.NoSuchElementException("Book not found");
        }
        repository.deleteById(id);
    }
}