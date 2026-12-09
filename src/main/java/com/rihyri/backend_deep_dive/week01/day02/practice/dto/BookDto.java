package com.rihyri.backend_deep_dive.week01.day02.practice.dto;

import lombok.Getter;

@Getter
public class BookDto {

    private final String title;

    private final String author;

    private String isbn;

    private String category;

    public BookDto(String title, String author, String isbn, String category) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.category = category;
    }
}
