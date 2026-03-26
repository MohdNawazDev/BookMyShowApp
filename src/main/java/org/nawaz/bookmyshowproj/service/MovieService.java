package org.nawaz.bookmyshowproj.service;

import lombok.AllArgsConstructor;
import org.nawaz.bookmyshowproj.entity.Movie;
import org.nawaz.bookmyshowproj.repository.MovieRepository;
import org.springframework.stereotype.Service;
import  java.util.List;

@Service
@AllArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;

    public Movie addMovie(Movie movie)
    {
        return movieRepository.save(movie);
    }


    private List<Movie> getAllMovies()
    {
        return movieRepository.findAll();
    }

    public Movie getMovieById(Long id)
    {
        return movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie is not exist for a given id"+ id));
    }

    private List<Movie> searchByTitle(String title)
    {
        return movieRepository.findByTitleContainingIgnoreCase(title);

    }

    private List<Movie> searchByGenre(String genre)
    {
        return movieRepository.findByGenre(genre);

    }

    private List<Movie> searchByLanguage(String language)
    {
        return movieRepository.findByLanguage(language);

    }

    //update and delete movie






}
