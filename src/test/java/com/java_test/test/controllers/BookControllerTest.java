package com.java_test.test.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java_test.test.dtos.BookDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BookControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper om;

    @Test
    void crudFlow() throws Exception {
        BookDTO payload = new BookDTO(null, "Refactoring", "Martin Fowler", "REF-1999", 1999);

        // Create
        String res = mvc.perform(post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(om.writeValueAsString(payload)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id", notNullValue()))
            .andExpect(jsonPath("$.title").value("Refactoring"))
            .andReturn().getResponse().getContentAsString();

        BookDTO created = om.readValue(res, BookDTO.class);

        // Get
        mvc.perform(get("/api/books/{id}", created.getId()))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.author").value("Martin Fowler"));

        // Update
        created.setTitle("Refactoring (2nd)");
        mvc.perform(put("/api/books/{id}", created.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(om.writeValueAsString(created)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.title").value("Refactoring (2nd)"));

        // List
        mvc.perform(get("/api/books"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content", not(empty())))
            .andExpect(jsonPath("$.totalElements", greaterThanOrEqualTo(1)));

        // Delete
        mvc.perform(delete("/api/books/{id}", created.getId()))
            .andExpect(status().isNoContent());
    }
}
