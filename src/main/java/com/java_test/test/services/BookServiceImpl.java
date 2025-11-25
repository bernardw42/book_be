package com.java_test.test.services;

import com.java_test.test.dtos.BookDTO;
import com.java_test.test.dtos.PageResponse;
import com.java_test.test.exceptions.NotFoundException;
import com.java_test.test.mappers.BookMapper;
import com.java_test.test.models.Book;
import com.java_test.test.repositories.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository repo;

    public BookServiceImpl(BookRepository repo) {
        this.repo = repo;
    }

    @Override
    public BookDTO create(BookDTO dto) {
        Book b = BookMapper.toEntity(dto);
        b = repo.save(b);
        return BookMapper.toDto(b);
    }

    @Override
    @Transactional(readOnly = true)
    public BookDTO get(Long id) {
        Book b = repo.findById(id).orElseThrow(() -> new NotFoundException("Book not found"));
        return BookMapper.toDto(b);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<BookDTO> list(int page, int size) {
        Page<Book> p = repo.findAll(PageRequest.of(page, size));
        return new PageResponse<>(
            p.map(BookMapper::toDto).getContent(),
            p.getTotalElements(),
            p.getTotalPages(),
            page,
            size
        );
    }

    @Override
    public BookDTO update(Long id, BookDTO dto) {
        Book b = repo.findById(id).orElseThrow(() -> new NotFoundException("Book not found"));
        BookMapper.copy(dto, b);
        return BookMapper.toDto(repo.save(b));
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new NotFoundException("Book not found");
        repo.deleteById(id);
    }
}
