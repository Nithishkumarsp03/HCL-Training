
package com.get.books.mapper;

import com.get.books.dto.BookRequest;
import com.get.books.dto.BookResponse;
import com.get.books.model.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public Book toEntity(BookRequest request) {
        return new Book(
                null,
                request.title(),
                request.author(),
                request.isbn(),
                request.price()
        );
    }

    public BookResponse toResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getPrice()
        );
    }

    public void updateEntity(Book book, BookRequest request) {
        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setIsbn(request.isbn());
        book.setPrice(request.price());
    }
}
