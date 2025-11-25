package com.java_test.test.services;

import com.java_test.test.dtos.BookDTO;
import com.java_test.test.dtos.PageResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class BookServiceTest {

    @Autowired
    private BookService service;

    @Test
    void createAndGetAndList() {
        BookDTO created = service.create(new BookDTO(null, "DDD", "Evans", "DDD-001", 2004));
        assertThat(created.getId()).isNotNull();

        BookDTO fetched = service.get(created.getId());
        assertThat(fetched.getTitle()).isEqualTo("DDD");

        PageResponse<BookDTO> page = service.list(0, 10);
        assertThat(page.getTotalElements()).isGreaterThanOrEqualTo(1);
    }
}
