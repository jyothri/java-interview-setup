package com.real.interview.controller;

import com.real.interview.model.Movie;
import com.real.interview.service.MovieService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/movies/")
public class MovieController {
  private final MovieService movieService;

  public MovieController(MovieService movieService) {
    this.movieService = movieService;
  }

  @PostMapping
  public Movie createMovie(@RequestBody Movie newMovie) {
    return movieService.createMovie((newMovie));
  }

  @GetMapping("{id}")
  public ResponseEntity<Movie> getMovie(@PathVariable Long id) {
    Movie movie = movieService.getMovieById(id);
    return ResponseEntity.status(HttpStatus.CREATED).body(movie);
  }

  @PutMapping("{id}")
  public ResponseEntity<Movie> deleteMovie(@RequestBody Movie movie, @PathVariable Long id) {
    if (movie.id() != id) {
      throw new IllegalArgumentException("Mismatch in id and entity passed");
    }
    return ResponseEntity.ok(movieService.updateMovie(movie));
  }

  @DeleteMapping("{id}")
  ResponseEntity<Movie> deleteMovie(@PathVariable Long id) {
    movieService.deleteMovie(id);
    return ResponseEntity.noContent().build();
  }

  @GetMapping
  public ResponseEntity<List<Movie>> getAllMovies() {
    return ResponseEntity.ok(movieService.getAllMovies());
  }
}
