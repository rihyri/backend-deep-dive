package com.rihyri.backend_deep_dive.week01.day02.practice.repository;

import com.rihyri.backend_deep_dive.week01.day02.practice.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findById(Long id);

    List<Book> findAll();

    List<Book> findByCategoryOrderByCreatedAtDesc(String category);

    @Query("SELECT b FROM Book b WHERE b.category = :category order by b.createdAt DESC")
    List<Book> findBookByCategory(@Param("category") String category);
}
