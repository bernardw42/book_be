package com.java_test.test.mappers;

import com.java_test.test.dtos.BookDTO;
import com.java_test.test.models.Book;

public class BookMapper {

    private BookMapper() {}

    public static BookDTO toDto(Book e) {
        if (e == null) return null;
        return new BookDTO(
            e.getId(),
            e.getTitle(),
            e.getAuthor(),
            e.getIsbn(),
            e.getYearPublished()
        );
    }

    public static Book toEntity(BookDTO d) {
        if (d == null) return null;
        Book b = new Book();
        b.setId(d.getId());
        b.setTitle(d.getTitle());
        b.setAuthor(d.getAuthor());
        b.setIsbn(d.getIsbn());
        b.setYearPublished(d.getYearPublished());
        return b;
    }

    public static void copy(BookDTO src, Book target) {
        if (src.getTitle() != null) target.setTitle(src.getTitle());
        if (src.getAuthor() != null) target.setAuthor(src.getAuthor());
        if (src.getIsbn() != null) target.setIsbn(src.getIsbn());
        if (src.getYearPublished() != null) target.setYearPublished(src.getYearPublished());
    }
}
