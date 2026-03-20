package com.example.Movies;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

import java.util.List;

// This class models one MongoDB document from the movie collection.
@Document(collection = "movie")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Movie {

    @Id
    private ObjectId id;

    // Field names usually match JSON keys coming from MongoDB.
    private String imdbId;

    private String title;
    private String releaseDate;
    private String trailerLink;
    private String poster;
    private List<String> genres;
    private List<String> backdrops;

    // @DocumentReference is Spring Data MongoDB's way to model a reference to another document.
    // This field name suggests "review ids", but the annotation suggests document references,
    // so this is one of the places worth revisiting as you keep learning the data model.
    @DocumentReference
    private List<String> reviewIds;
}
