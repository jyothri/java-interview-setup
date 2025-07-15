package com.real.interview;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.real.interview.model.Movie;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
public class MovieControllerTest {
  @Autowired private MockMvc mockMvc;
  @Autowired private ObjectMapper mapper;

  @Test
  public void createReadUpdateDeleteMovie() throws Exception {
    Movie movie = new Movie(1L, "Jurassic World", 2004);
    String json = mapper.writeValueAsString(movie);

    // Create Movie
    MvcResult result =
        this.mockMvc
            .perform(
                post("/api/movies/")
                    .content(json)
                    .contentType(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.title").value("Jurassic World"))
            .andReturn();
    Movie created =
        mapper.readValue(
            result.getResponse().getContentAsString(StandardCharsets.UTF_8), Movie.class);
    assertThat(created.id()).isNotNull();

    // Read movie
    this.mockMvc
        .perform(get("/api/movies/" + created.id()))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.title").value("Jurassic World"))
        .andExpect(jsonPath("$.year").value("2004"));

    // Update movie
    Movie updated = new Movie(movie.id(), "Jurassic World 2", movie.year());
    json = mapper.writeValueAsString(updated);
    this.mockMvc
        .perform(
            put("/api/movies/" + created.id())
                .content(json)
                .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(movie.id()))
        .andExpect(jsonPath("$.title").value("Jurassic World 2"))
        .andExpect(jsonPath("$.year").value("2004"));

    // Delete movie
    this.mockMvc.perform(delete("/api/movies/" + created.id())).andExpect(status().isOk());
  }
}
