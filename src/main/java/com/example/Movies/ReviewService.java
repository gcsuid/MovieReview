package com.example.Movies;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

// This service handles creation of reviews and then links them back to a movie.
@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final MongoTemplate mongoTemplate;

    // Constructor injection makes dependencies explicit and is easier to test.
    public ReviewService(ReviewRepository reviewRepository, MongoTemplate mongoTemplate) {
        this.reviewRepository = reviewRepository;
        this.mongoTemplate = mongoTemplate;
    }

    public Review createReview(String reviewBody, String imdbId) {
        // Create a plain Java object first.
        Review review = new Review(reviewBody);

        // insert(...) writes a new document to MongoDB and returns the saved object.
        Review savedReview = reviewRepository.insert(review);

        // MongoTemplate is used here for a custom update on the movie collection.
        // Query.query(...) builds the "find" part, and Update().push(...) adds a value into an array field.
        mongoTemplate.updateFirst(
                Query.query(org.springframework.data.mongodb.core.query.Criteria.where("imdbId").is(imdbId)),
                new Update().push("reviewIds", savedReview.getId().toHexString()),
                Movie.class
        );

        // Service methods commonly return the created/updated entity to the controller.
        return savedReview;
    }
}
