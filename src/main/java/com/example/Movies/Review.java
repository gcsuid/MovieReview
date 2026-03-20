package com.example.Movies;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

// @Data from Lombok generates getters, setters, toString, equals, and hashCode at compile time.
@Data
// Generates a no-argument constructor: new Review()
@NoArgsConstructor
// Generates a constructor with all fields: new Review(id, review)
@AllArgsConstructor
// Marks this class as a MongoDB document.
// Note: in this repo, the collection name here should be reviewed because it currently says "movies".
@Document(collection = "movies")
public class Review {
    // @Id marks the MongoDB primary key field.
    @Id
    private ObjectId id;

    // This becomes a field inside the MongoDB document.
    private String review;

    // Custom constructor used when only the review text is known.
    public Review(String review) {
        this.review = review;
    }
}
