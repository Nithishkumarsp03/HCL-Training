package com.get.books.service;

import com.get.books.entity.Book;
import com.get.books.entity.BorrowRecord;
import com.get.books.repository.BookRepository;
import com.get.books.repository.BorrowRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BorrowService {

    private final BookRepository bookRepository;
    private final BorrowRecordRepository borrowRepository;

    public BorrowService(
            BookRepository bookRepository,
            BorrowRecordRepository borrowRepository
    ) {
        this.bookRepository = bookRepository;
        this.borrowRepository = borrowRepository;
    }

    @Transactional(rollbackFor = Exception.class)
    public void borrowBook(Long bookId, String borrowerName) throws Exception {

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (borrowerName == null || borrowerName.isBlank()) {
            throw new IllegalArgumentException("Borrower name is required");
        }

        // Save borrow record.
        borrowRepository.save(new BorrowRecord(book, borrowerName));

        // Simulate a failure to demonstrate rollback.
        if (borrowerName.equalsIgnoreCase("FAIL")) {
            throw new Exception("Simulated borrowing failure");
        }
    }
}