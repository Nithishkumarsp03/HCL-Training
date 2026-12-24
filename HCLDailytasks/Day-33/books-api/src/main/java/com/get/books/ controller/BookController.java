package com.get.books.controller;

import com.get.books.entity.Book;
import com.get.books.service.BookService;
import com.get.books.service.BorrowService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    private final BookService bookService;
    private final BorrowService borrowService;

    public BookController(
            BookService bookService,
            BorrowService borrowService
    ) {
        this.bookService = bookService;
        this.borrowService = borrowService;
    }

    @GetMapping
    public Page<Book> getBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "title") String sortBy
    ) {
        return bookService.getBooks(page, size, sortBy);
    }

    @GetMapping("/search")
    public Page<Book> search(
            @RequestParam String title,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return bookService.search(title, page, size);
    }

    @PostMapping("/{id}/borrow")
    public String borrow(
            @PathVariable Long id,
            @RequestParam String borrower
    ) throws Exception {
        borrowService.borrowBook(id, borrower);
        return "Book borrowed successfully";
    }
}