package com.get.books.repository;

import com.get.books.entity.Book;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    Page<Book> findByTitleContainingIgnoreCase(
            String title,
            Pageable pageable
    );

    // Fetch join avoids N+1 when loading authors with books.
    @Query("""
            SELECT DISTINCT a
            FROM Author a
            LEFT JOIN FETCH a.books
            WHERE a.id = :authorId
            """)
    List<Book> findBooksWithAuthor(@Param("authorId") Long authorId);
}