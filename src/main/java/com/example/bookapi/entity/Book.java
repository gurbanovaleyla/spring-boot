package com.example.bookapi.entity;

import jakarta.persistence.*;
import lombok.*;

// FLOW 3/3: One Book = one row. The data ends here.
// NEW: This class is a database table. One object is one row.
@Entity
// NEW: The table name.
@Table(name = "books")
// NEW: Lombok writes getters, setters, constructors and a builder.
// You will not see them in the source.
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Book {

    // NEW: The primary key: the value that identifies the row.
    @Id
    // NEW: The database makes the id (auto increment).
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // NEW: Column rules: NOT NULL and VARCHAR(200).
    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false)
    private String author;

    // NEW: No two books may share an ISBN.
    @Column(nullable = false, unique = true, length = 20)
    private String isbn;

    // No annotation: a nullable column, published_year.
    private Integer publishedYear;
}