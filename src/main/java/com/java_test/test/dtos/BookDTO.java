package com.java_test.test.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class BookDTO {

    private Long id;

    @NotBlank
    @Size(max = 160)
    private String title;

    @NotBlank
    @Size(max = 120)
    private String author;

    @Size(max = 32)
    private String isbn;

    @NotNull
    @Min(1400)
    @Max(2100)
    private Integer yearPublished;

    public BookDTO() {}

    public BookDTO(Long id, String title, String author, String isbn, Integer yearPublished) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.yearPublished = yearPublished;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public Integer getYearPublished() { return yearPublished; }
    public void setYearPublished(Integer yearPublished) { this.yearPublished = yearPublished; }
}
