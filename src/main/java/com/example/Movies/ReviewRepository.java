package com.example.Movies;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

// Same repository pattern as MovieRepository, but for Review documents.
@Repository
public interface ReviewRepository extends MongoRepository<Review, ObjectId> {
}
