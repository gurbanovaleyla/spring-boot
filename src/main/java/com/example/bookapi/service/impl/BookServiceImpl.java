package com.example.bookapi.service.impl;

import com.example.bookapi.dto.BookRequest;
import com.example.bookapi.dto.BookResponse;
import com.example.bookapi.entity.Book;
import com.example.bookapi.repository.BookRepository;
import com.example.bookapi.service.BookService;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {

    // NEW: The service now reads and writes through the repository.
    private final BookRepository repository;

    public BookServiceImpl(BookRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<BookResponse> findAll() {
        // NEW: Entities to response records, one by one.
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public Optional<BookResponse> findById(Long id) {
        // Found: convert it. Not found: empty.
        return repository.findById(id).map(this::toResponse);
    }

    @Override
    public BookResponse create(BookRequest request) {
        // NEW: INSERT. Returns the saved row with its new id.
        return toResponse(repository.save(toEntity(request)));
    }

    @Override
    public Optional<BookResponse> update(Long id, BookRequest request) {
        // Load the book, then change its fields.
            return repository.findById(id).map(book -> {
            book.setTitle(request.title());
            book.setAuthor(request.author());
            book.setIsbn(request.isbn());
            book.setPublishedYear(request.publishedYear());
            // NEW: The book already has an id, so save() runs an UPDATE.
            return toResponse(repository.save(book));
            });
    }

    @Override
    public boolean delete(Long id) {
        // NEW: Check first, so the caller can get a 404.
        if (!repository.existsById(id)) {
            return false;
        }
        // DELETE the row.
        repository.deleteById(id);
        return true;
    }

    // Request to entity: what we save.
    private Book toEntity(BookRequest r) {
    return Book.builder().title(r.title()).author(r.author())
    .isbn(r.isbn()).publishedYear(r.publishedYear()).build();
    }

   // Entity to response: what we send.
    private BookResponse toResponse(Book b) {
    return new BookResponse(
    b.getId(), b.getTitle(), b.getAuthor(), b.getIsbn(), b.getPublishedYear());
    }
}