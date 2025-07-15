package com.real.interview.controller;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.real.interview.model.Movie;
import com.real.interview.service.MovieService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
public class MovieControllerTest {
  @Autowired private MockMvc mockMvc;

  @MockitoBean private MovieService service;

  @Test
  public void shouldReturnMovie() throws Exception {
    Movie movie = new Movie(1L, "Jurassic World", 2004);
    when(service.getMovieById(1)).thenReturn(movie);

    this.mockMvc
        .perform(get("/api/movies/1"))
        .andExpect(status().isOk())
        .andExpect(content().string(containsString("Jurassic World")));
  }
}
