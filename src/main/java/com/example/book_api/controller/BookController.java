package com.example.book_api.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {
    @GetMapping
    public List <String> findAll() {
        return List.of("Clean Code", "Effective Java");
    }
}
