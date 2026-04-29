package com.library.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDate;

@Data
public class BookRequest {
    @NotBlank private String title;
    @NotBlank private String author;
    private String isbn;
    private String genre;
    private int totalCopies;
    private LocalDate publishedDate;
}