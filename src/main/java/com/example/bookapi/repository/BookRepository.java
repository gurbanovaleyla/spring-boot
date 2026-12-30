package com.example.bookapi.repository;

import com.example.bookapi.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

// FLOW 2/3: An interface. Spring writes the SQL. →
// NEW: Gives save, findAll, findById, delete ... with no code.
// Book = the entity, Long = the id type.
public interface BookRepository extends JpaRepository<Book, Long> {

}