package com.library.controller;

import com.library.dto.response.ApiResponse;
import com.library.entity.BorrowRecord;
import com.library.service.BorrowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrow")
@RequiredArgsConstructor
public class BorrowController {

    private final BorrowService borrowService;

    @PostMapping("/issue")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<ApiResponse<BorrowRecord>> issueBook(
            @RequestParam Long bookId,
            @RequestParam Long memberId) {
        BorrowRecord record = borrowService.issueBook(bookId, memberId);
        return ResponseEntity.ok(ApiResponse.ok("Book issued successfully", record));
    }

    @PostMapping("/return/{recordId}")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<ApiResponse<BorrowRecord>> returnBook(
            @PathVariable Long recordId) {
        BorrowRecord record = borrowService.returnBook(recordId);
        return ResponseEntity.ok(ApiResponse.ok("Book returned successfully", record));
    }

    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<ApiResponse<List<BorrowRecord>>> getAllRecords() {
        List<BorrowRecord> records = borrowService.getAllRecords();
        return ResponseEntity.ok(ApiResponse.ok("Records fetched", records));
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<ApiResponse<List<BorrowRecord>>> getByMember(
            @PathVariable Long memberId) {
        List<BorrowRecord> records = borrowService.getRecordsByMember(memberId);
        return ResponseEntity.ok(ApiResponse.ok("Member records fetched", records));
    }

    @GetMapping("/overdue")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<ApiResponse<List<BorrowRecord>>> getOverdue() {
        List<BorrowRecord> records = borrowService.getOverdueRecords();
        return ResponseEntity.ok(ApiResponse.ok("Overdue records fetched", records));
    }
}