package com.java_test.test.services;

import com.java_test.test.dtos.BookDTO;
import com.java_test.test.dtos.PageResponse;

public interface BookService {
    BookDTO create(BookDTO dto);
    BookDTO get(Long id);
    PageResponse<BookDTO> list(int page, int size);
    BookDTO update(Long id, BookDTO dto);
    void delete(Long id);
}
