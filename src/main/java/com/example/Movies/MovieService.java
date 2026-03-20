package com.example.Movies;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// @Service marks this class as business logic layer.
// Controllers should stay thin and delegate work here.
@Service
public class MovieService {
    // Spring injects the repository bean so service methods can talk to the database layer.
    @Autowired
    private MovieRepository movieRepository;

    // A service method is plain Java. It usually coordinates repository calls,
    // validation, mapping, or other business rules.
    public List<Movie> allMovies(){
        return movieRepository.findAll();
    }

    public Optional<Movie> singleMovie(String  imdbId){
        return movieRepository.findMovieByImdbId(imdbId);
    }
}
