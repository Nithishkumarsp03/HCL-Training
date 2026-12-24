package com.get.books.repository;

import com.get.books.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository
        extends JpaRepository<Author, Long> {
}