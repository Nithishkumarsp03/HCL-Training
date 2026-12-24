package com.get.books.repository;

import com.get.books.entity.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowRecordRepository
        extends JpaRepository<BorrowRecord, Long> {
}