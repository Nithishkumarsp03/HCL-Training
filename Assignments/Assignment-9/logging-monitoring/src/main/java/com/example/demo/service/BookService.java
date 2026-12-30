package com.example.demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private static final Logger log =
            LoggerFactory.getLogger(BookService.class);

    public String getBook(Long id) {
        log.info("Fetching book with ID: {}", id);

        try {
            if (id == null || id <= 0) {
                log.warn("Invalid book ID received: {}", id);
                throw new IllegalArgumentException("Invalid book ID");
            }

            // Replace with actual repository operation
            return "Book " + id;

        } catch (Exception ex) {
            log.error("Failed to fetch book with ID: {}", id, ex);
            throw ex;
        }
    }
}