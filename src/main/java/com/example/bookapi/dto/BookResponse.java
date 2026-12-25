package com.example.bookapi.dto;

public record BookResponse(
        long id, String title, String author, String isbn, Integer publishedYear) {
}
