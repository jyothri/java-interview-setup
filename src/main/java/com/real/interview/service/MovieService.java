package com.real.interview.service;

import com.real.interview.dao.MovieRepository;
import com.real.interview.entity.MovieEntity;
import com.real.interview.exception.MovieNotFoundException;
import com.real.interview.model.Movie;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class MovieService {
  private final MovieRepository movieRepository;

  public MovieService(MovieRepository movieRepository) {
    this.movieRepository = movieRepository;
  }

  public Movie getMovieById(long id) {
    return movieRepository.findById(id).map(this::entityToModel).get();
  }

  public Movie createMovie(Movie newMovie) {
    MovieEntity entity = new MovieEntity(newMovie.title(), newMovie.year());
    movieRepository.save(entity);
    return entityToModel(entity);
  }

  public void deleteMovie(long id) {
    movieRepository
        .findById(id)
        .map(movieEntity -> movieEntity.getId())
        .ifPresent(movieRepository::deleteById);
  }

  public Movie updateMovie(Movie movie) {
    Optional<MovieEntity> movieEntityOptional = movieRepository.findById(movie.id());
    if (!movieEntityOptional.isPresent()) {
      String message = String.format("Cannot find movie with id=%s", movie.id());
      throw new MovieNotFoundException(message);
    }
    MovieEntity movieEntity = movieEntityOptional.get();
    movieEntity.setTitle(movie.title());
    movieEntity.setYear(movie.year());
    movieEntity = movieRepository.save(movieEntity);
    return entityToModel(movieEntity);
  }

  public List<Movie> getAllMovies() {
    return movieRepository.findAll().stream()
        .map(e -> new Movie(e.getId(), e.getTitle(), e.getYear()))
        .collect(Collectors.toList());
  }

  private Movie entityToModel(MovieEntity movieEntity) {
    return new Movie(movieEntity.getId(), movieEntity.getTitle(), movieEntity.getYear());
  }
}
