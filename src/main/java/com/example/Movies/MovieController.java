package com.example.Movies;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

// @RestController means:
// 1. this class handles HTTP requests
// 2. return values are written directly as JSON instead of rendering an HTML view
@RestController
// Base URL for every endpoint in this controller.
@RequestMapping("/api/v1/movies")
public class MovieController {
	// @Autowired asks Spring to inject a matching bean here.
	// In larger projects, constructor injection is usually preferred.
	@Autowired
	private MovieService movieService;

	// Handles GET /api/v1/movies
	// ResponseEntity lets you control both the response body and HTTP status code.
	@GetMapping
	public ResponseEntity<List<Movie>> allMovies() {
		return ResponseEntity.ok(movieService.allMovies());
	}

	// Handles GET /api/v1/movies/{imdbId}
	// @PathVariable reads the value from the URL and passes it into the method parameter.
	@GetMapping("/{imdbId}")
	public ResponseEntity<Optional<Movie>> getSingleMovie(@PathVariable String imdbId){
		return new ResponseEntity<Optional<Movie>>(movieService.singleMovie(imdbId), HttpStatus.OK);
	}
}
