package com.example.bookapi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// TODO: a record with title, author, isbn and publishedYear (Integer)
//   title: not blank, at most 200 characters
//   author and isbn: not blank
//   publishedYear: not null, between 1450 and 2100
public record BookRequest(
    @NotBlank @Size(max = 200) String title,
    @NotBlank String author,
    @NotBlank String isbn,
    @NotNull @Min(1450) @Max(2100) Integer publishedYear) {
}