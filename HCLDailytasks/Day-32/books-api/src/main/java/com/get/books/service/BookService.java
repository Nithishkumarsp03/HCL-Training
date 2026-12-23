package com.get.books.service;

import com.get.books.entity.Book;
import com.get.books.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public Book create(Book book) {
        return repository.save(book);
    }

    public List<Book> getAll() {
        return repository.findAll();
    }

    public Book getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }

    public List<Book> searchByAuthor(String author) {
        return repository.findByAuthorContainingIgnoreCase(author);
    }

    public List<Book> getBooksAbovePrice(Double price) {
        return repository.findBooksAbovePrice(price);
    }

    public List<Book> searchByTitle(String keyword) {
        return repository.searchByTitle(keyword);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}