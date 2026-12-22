package com.example.bookapi.service.impl;

import com.example.bookapi.service.BookService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {

    private final List<String> titles = new ArrayList<>(List.of("Clean Code", "Effective Java", "Refactoring"));

    @Override
    public List<String> findAllTitles() {
        return List.copyOf(titles);
    }
}