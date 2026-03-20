package com.example.Movies;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// @Repository marks this as a persistence-layer component.
// Extending MongoRepository gives ready-made methods like findAll(), findById(), save(), deleteById().
@Repository
public interface MovieRepository extends MongoRepository<Movie, ObjectId> {

    // Spring Data parses the method name and creates the query automatically.
    // "findMovieByImdbId" means: find one Movie where imdbId matches the given value.
    Optional<Movie> findMovieByImdbId(String imdbId);
}
