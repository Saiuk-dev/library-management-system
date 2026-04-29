package com.library.repository;

import com.library.entity.BorrowRecord;
import com.library.entity.BorrowStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;

public interface BorrowRepository extends JpaRepository<BorrowRecord, Long> {

    List<BorrowRecord> findByMemberId(Long memberId);

    List<BorrowRecord> findByStatus(BorrowStatus status);

    @Query("SELECT b FROM BorrowRecord b WHERE b.dueDate = :date AND b.status = 'BORROWED'")
    List<BorrowRecord> findDueOn(LocalDate date);

    @Modifying
    @Query("UPDATE BorrowRecord b SET b.status = 'OVERDUE' " +
           "WHERE b.dueDate < :today AND b.status = 'BORROWED'")
    void markOverdue(LocalDate today);
}