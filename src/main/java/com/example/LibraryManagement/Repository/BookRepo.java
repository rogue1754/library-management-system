package com.example.LibraryManagement.Repository;

import com.example.LibraryManagement.Models.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepo extends JpaRepository<Book, Integer> {
    @Query("SELECT b FROM Book b WHERE " +
            " LOWER(b.title) LIKE LOWER(CONCAT('%',:keyword,'%'))")
    Page<Book> searchKeyword(@Param("keyword") String keyword, Pageable pageable);
}
