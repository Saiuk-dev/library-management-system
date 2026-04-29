package com.library.service;

import com.library.entity.*;
import com.library.exception.BookNotFoundException;
import com.library.exception.BookNotAvailableException;
import com.library.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BorrowService {

    private final BorrowRepository borrowRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    @Transactional
    public BorrowRecord issueBook(Long bookId, Long memberId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(bookId));

        if (book.getAvailableCopies() < 1) {
            throw new BookNotAvailableException();
        }

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found"));

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        BorrowRecord record = BorrowRecord.builder()
                .book(book)
                .member(member)
                .borrowDate(LocalDate.now())
                .dueDate(LocalDate.now().plusDays(14))
                .status(BorrowStatus.BORROWED)
                .fine(BigDecimal.ZERO)
                .build();

        return borrowRepository.save(record);
    }

    @Transactional
    public BorrowRecord returnBook(Long recordId) {
        BorrowRecord record = borrowRepository.findById(recordId)
                .orElseThrow(() -> new RuntimeException("Borrow record not found"));

        record.setReturnDate(LocalDate.now());
        record.setStatus(BorrowStatus.RETURNED);
        record.setFine(calculateFine(record));

        Book book = record.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        return borrowRepository.save(record);
    }

    public List<BorrowRecord> getAllRecords() {
        return borrowRepository.findAll();
    }

    public List<BorrowRecord> getRecordsByMember(Long memberId) {
        return borrowRepository.findByMemberId(memberId);
    }

    public List<BorrowRecord> getOverdueRecords() {
        return borrowRepository.findByStatus(BorrowStatus.OVERDUE);
    }

    private BigDecimal calculateFine(BorrowRecord record) {
        if (record.getReturnDate().isAfter(record.getDueDate())) {
            long overdueDays = ChronoUnit.DAYS.between(
                    record.getDueDate(), record.getReturnDate());
            return BigDecimal.valueOf(overdueDays * 5); // ₹5 per day
        }
        return BigDecimal.ZERO;
    }
}