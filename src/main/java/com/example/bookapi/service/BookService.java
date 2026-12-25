package com.example.bookapi.service;

import com.example.bookapi.dto.BookRequest;
import com.example.bookapi.dto.BookResponse;

import java.util.List;

public interface BookService {
    List<BookResponse> findAll();

    BookResponse create(BookRequest bookRequest);
}
