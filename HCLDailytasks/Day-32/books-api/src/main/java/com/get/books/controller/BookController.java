package com.get.books.controller;

import com.get.books.entity.Book;
import com.get.books.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book create(@RequestBody Book book) {
        return service.create(book);
    }

    @GetMapping
    public List<Book> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Book getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/search/author")
    public List<Book> searchByAuthor(@RequestParam String author) {
        return service.searchByAuthor(author);
    }

    @GetMapping("/search/price")
    public List<Book> getBooksAbovePrice(@RequestParam Double price) {
        return service.getBooksAbovePrice(price);
    }

    @GetMapping("/search/title")
    public List<Book> searchByTitle(@RequestParam String keyword) {
        return service.searchByTitle(keyword);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}