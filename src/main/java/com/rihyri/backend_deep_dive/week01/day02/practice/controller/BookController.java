package com.rihyri.backend_deep_dive.week01.day02.practice.controller;

import com.rihyri.backend_deep_dive.week01.day02.practice.dto.BookDto;
import com.rihyri.backend_deep_dive.week01.day02.practice.entity.Book;
import com.rihyri.backend_deep_dive.week01.day02.practice.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    // 도서 등록
    @PostMapping
    public Book registerBook(@RequestBody @Validated BookDto bookDto) {

        Book book = bookService.save(bookDto);
        return book;
    }

    // 도서 단건 조회
    @GetMapping("/{id}")
    public Book findById(@PathVariable Long id) {

        return bookService.findById(id);
    }

    // 전체 도서 조회 & 카테고리별 조회
    @GetMapping
    public List<Book> getBooks(@RequestParam(required = false) String category) {

        if (category == null || category.isBlank()) {
            return bookService.findAll();
        }

        return bookService.findByCategory(category);
    }


    // 카테고리별 조회 (@Query)
    @GetMapping("/query")
    public List<Book> findByCategoryQuery(@RequestParam String category) {

        return bookService.findByCategoryQuery(category);
    }
}
