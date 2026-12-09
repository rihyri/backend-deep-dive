package com.rihyri.backend_deep_dive.week01.day02.practice.service;

import com.rihyri.backend_deep_dive.week01.day02.practice.dto.BookDto;
import com.rihyri.backend_deep_dive.week01.day02.practice.entity.Book;
import com.rihyri.backend_deep_dive.week01.day02.practice.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    // 도서 등록
    public Book save(BookDto bookDto) {
        Book book = new Book(
                bookDto.getTitle(),
                bookDto.getAuthor(),
                bookDto.getIsbn(),
                bookDto.getCategory()
        );

        return bookRepository.save(book);
    }

    // 도서 단건 조회
    public Book findById(Long id) {

        return bookRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "ID와 일치하는 도서를 찾을 수 없습니다."
                )
        );
    }

    // 전체 도서 조회
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    // 카테고리별 조회 (JPA)
    public List<Book> findByCategory(String category) {
        return bookRepository.findByCategoryOrderByCreatedAtDesc(category);
    }

    // 카테고리별 조회 (@Query)
    public List<Book> findByCategoryQuery(String category) {
        return bookRepository.findBookByCategory(category);
    }
}
