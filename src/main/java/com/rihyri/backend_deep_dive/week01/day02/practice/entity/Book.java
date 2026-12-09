package com.rihyri.backend_deep_dive.week01.day02.practice.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Entity
@Table(name = "books")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false, length = 100)
    String title;

    @Column(nullable = false, length = 50)
    String author;

    @Column(nullable = false, length = 20, unique = true)
    String isbn;

    @Column(nullable = false, length = 30)
    String category;

    @CreationTimestamp
    LocalDateTime createdAt;

    @Builder
    public Book(
            String title,
            String author,
            String isbn,
            String category
    ) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.category = category;
    }
}
