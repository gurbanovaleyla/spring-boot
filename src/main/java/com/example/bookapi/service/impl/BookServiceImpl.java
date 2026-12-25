package com.example.bookapi.service.impl;

import com.example.bookapi.dto.BookRequest;
import com.example.bookapi.dto.BookResponse;
import com.example.bookapi.service.BookService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {

    private final List<BookResponse> books = new CopyOnWriteArrayList<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public List<BookResponse> findAll() {
        return List.copyOf(books);
    }

    @Override
    public BookResponse create(BookRequest r) {
        BookResponse book = new BookResponse(
                sequence.incrementAndGet(), r.title(), r.author(), r.isbn(), r.publishedYear());
        books.add(book);
        return book;
    }
}