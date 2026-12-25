package com.example.bookapi.dto;

import com.example.bookapi.util.IsbnValidator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;

public record BookRequest(
    @NotBlank @Size(max = 200) String title,
    @NotBlank String author,
    @NotBlank String isbn,
    @NotNull @Min(1450) @Max(2100) Integer publishedYear) {

    @JsonIgnore
    @AssertTrue(message = "isbn must be a valid ISBN-13")
    public boolean isIsbnValid() {
        return isbn == null || isbn.isBlank() || IsbnValidator.isValid(isbn);
    }
}

