package com.library.repository;

import com.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByIsbn(String isbn);

    @Query("SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%',:keyword,'%')) " +
           "OR LOWER(b.author) LIKE LOWER(CONCAT('%',:keyword,'%'))")
    List<Book> searchByKeyword(String keyword);

    List<Book> findByGenre(String genre);
}