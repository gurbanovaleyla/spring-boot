package com.example.bookapi.controller;

import com.example.bookapi.service.BookService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    // TODO 1: a private final field of type BookService
    private final BookService bookService;

    // TODO 2: a constructor that receives the BookService and stores it
    //         (Spring passes it in: this is dependency injection)
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<String> findAll() {
        // TODO 3: ask the service for the titles instead of listing them here
        return bookService.findAllTitles();
    }
}