package com.java_test.test.repositories;

import com.java_test.test.models.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository repo;

    @Test
    void saveAndFindByIsbn() {
        Book b = new Book(null, "Clean Code", "Robert C. Martin", "ISBN-123", 2008);
        repo.save(b);

        assertThat(repo.existsByIsbn("ISBN-123")).isTrue();
        assertThat(repo.findByIsbn("ISBN-123")).isPresent();
    }
}
