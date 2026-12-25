package com.example.bookapi.service.impl;

import com.example.bookapi.dto.BookRequest;
import com.example.bookapi.dto.BookResponse;
import com.example.bookapi.service.BookService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {

    private final Map<Long, BookResponse> store = new ConcurrentSkipListMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public List<BookResponse> findAll() {
        return List.copyOf(store.values());
    }

    @Override
    public Optional<BookResponse> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public BookResponse create(BookRequest request) {
        Long id = sequence.incrementAndGet();
        BookResponse book = toResponse(id, request);
        store.put(id, book);
        return book;
    }

    @Override
    public Optional<BookResponse> update(Long id, BookRequest request) {
        return Optional.ofNullable(
                store.computeIfPresent(id, (key, old) -> toResponse(key, request)));
    }

    @Override
    public boolean delete(Long id) {
        return store.remove(id) != null;
    }

    private BookResponse toResponse(Long id, BookRequest r) {
        return new BookResponse(id, r.title(), r.author(), r.isbn(), r.publishedYear());
    }
}