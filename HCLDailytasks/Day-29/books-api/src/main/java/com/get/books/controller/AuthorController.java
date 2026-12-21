package com.get.books.controller;

import com.get.books.dto.BookResponse;
import com.get.books.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/authors")
public class AuthorController {

    private final BookService service;

    public AuthorController(BookService service) {
        this.service = service;
    }

    @GetMapping("/{authorId}/books")
    public List<BookResponse> getAuthorBooks(
            @PathVariable Long authorId
    ) {
        return service.getAuthorBooks(authorId);
    }
}