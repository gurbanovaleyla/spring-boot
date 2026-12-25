package com.example.bookapi.service;

import com.example.bookapi.dto.BookRequest;
import com.example.bookapi.dto.BookResponse;

import java.util.List;
import java.util.Optional;

public interface BookService {
    List<BookResponse> findAll();

    Optional<BookResponse> findById(Long id);

    BookResponse create(BookRequest bookRequest);

    Optional<BookResponse> update(Long id, BookRequest request);

    boolean delete(Long id);
}
