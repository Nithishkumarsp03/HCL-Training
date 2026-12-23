package com.get.books.controller;

import com.get.books.dto.BookRequest;
import com.get.books.dto.BookResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/v1/books")
@Tag(name = "Books", description = "Books management operations")
public class BookController {

    private final ConcurrentHashMap<Long, BookResponse> books =
            new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong();

    @Operation(
            summary = "Create a book",
            description = "Creates a new book after validating the request"
    )
    @ApiResponse(responseCode = "201", description = "Book created")
    @ApiResponse(
            responseCode = "400",
            description = "Invalid request",
            content = @Content(
                    examples = @ExampleObject(
                            value = """
                            {
                              "title": "Validation Failed",
                              "status": 400,
                              "detail": "Invalid book details"
                            }
                            """
                    )
            )
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponse create(@Valid @RequestBody BookRequest request) {

        Long id = idGenerator.incrementAndGet();

        BookResponse book = new BookResponse(
                id,
                request.title(),
                request.authorEmail(),
                request.isbn(),
                request.price()
        );

        books.put(id, book);
        return book;
    }

    @Operation(summary = "Get all books")
    @ApiResponse(responseCode = "200", description = "Books retrieved")
    @GetMapping
    public List<BookResponse> getAll() {
        return List.copyOf(books.values());
    }

    @Operation(summary = "Get book by ID")
    @ApiResponse(responseCode = "200", description = "Book found")
    @ApiResponse(responseCode = "404", description = "Book not found")
    @GetMapping("/{id}")
    public BookResponse getById(@PathVariable Long id) {

        BookResponse book = books.get(id);

        if (book == null) {
            throw new java.util.NoSuchElementException("Book not found");
        }

        return book;
    }
}