package com.rihyri.backend_deep_dive.week01.day02.practice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class BookDto {

    @NotBlank(message = "제목은 필수입니다.")
    @Size(max = 100, message = "제목은 100자 이하여야 합니다.")
    private final String title;

    @NotBlank(message = "저자는 필수입니다.")
    @Size(max = 50)
    private final String author;

    @NotBlank(message = "ISBN은 필수입니다.")
    @Size(max = 20)
    private final String isbn;

    @NotBlank(message = "카테고리는 필수입니다.")
    @Size(max = 30)
    private final String category;

    public BookDto(String title, String author, String isbn, String category) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.category = category;
    }
}
