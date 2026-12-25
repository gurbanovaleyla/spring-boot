package com.example.bookapi.dto;

public record BookResponse(
        Long id, String title, String author, String isbn, Integer publishedYear) {
}
