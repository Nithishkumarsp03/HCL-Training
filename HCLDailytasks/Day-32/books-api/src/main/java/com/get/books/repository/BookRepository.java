package com.get.books.repository;

import com.get.books.entity.Book;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    // Derived query method
    List<Book> findByAuthorContainingIgnoreCase(String author);

    Optional<Book> findByIsbn(String isbn);

    // JPQL query
    @Query("SELECT b FROM Book b WHERE b.price > :price")
    List<Book> findBooksAbovePrice(@Param("price") Double price);

    // Native SQL query
    @Query(value = "SELECT * FROM books WHERE title LIKE %:keyword%",
            nativeQuery = true)
    List<Book> searchByTitle(@Param("keyword") String keyword);
}