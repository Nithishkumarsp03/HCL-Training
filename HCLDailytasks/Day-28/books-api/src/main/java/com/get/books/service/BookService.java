
package com.get.books.service;

import com.get.books.dto.BookRequest;
import com.get.books.dto.BookResponse;
import com.get.books.mapper.BookMapper;
import com.get.books.model.Book;
import com.get.books.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repository;
    private final BookMapper mapper;

    public BookService(BookRepository repository, BookMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<BookResponse> getAllBooks(String title, String author) {
        return repository.findAll().stream()
                .filter(book -> title == null ||
                        book.getTitle().toLowerCase()
                                .contains(title.toLowerCase()))
                .filter(book -> author == null ||
                        book.getAuthor().toLowerCase()
                                .contains(author.toLowerCase()))
                .map(mapper::toResponse)
                .toList();
    }

    public BookResponse getBookById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() ->
                        new NoSuchElementException("Book not found: " + id));
    }

    public BookResponse createBook(BookRequest request) {
        Book book = mapper.toEntity(request);
        return mapper.toResponse(repository.save(book));
    }

    public BookResponse updateBook(Long id, BookRequest request) {
        Book book = repository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException("Book not found: " + id));

        mapper.updateEntity(book, request);
        return mapper.toResponse(repository.save(book));
    }

    public void deleteBook(Long id) {
        if (!repository.deleteById(id)) {
            throw new NoSuchElementException("Book not found: " + id);
        }
    }
}
