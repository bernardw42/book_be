package com.java_test.test.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.java_test.test.models.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByIsbn(String isbn);
    boolean existsByIsbn(String isbn);
}
