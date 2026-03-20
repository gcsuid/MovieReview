# Movies Assignment Diagnostics (March 20, 2026)

## Reported Problem
- Endpoint /api/v1/movies was returning an empty list.

## What Was Actually Wrong
1. Spring Boot 4 Mongo property prefix mismatch
- Project uses Spring Boot 4.0.3.
- Config used spring.data.mongodb.* which is for older setup patterns.
- In this project/runtime, Spring Boot 4 read spring.mongodb.* keys.
- Because of that mismatch, custom URI was ignored and app fell back to localhost:27017.

2. Collection name mismatch
- Entity was mapped to collection movies (plural).
- Real data in Atlas was inside collection movie (singular).
- So even with DB connection fixed, findAll could still return empty if collection mapping stayed plural.

## Evidence Collected
- Runtime logs showed Mongo client connecting to localhost:27017 before fix.
- Local database movies-db had no movie documents.
- Atlas database movies-db had documents in movie collection, while movies collection was empty.
- After config fix, runtime logs showed Atlas hosts (cluster0.irqmqzi.mongodb.net).

## Changes Made
1. Updated Mongo configuration keys for Spring Boot 4
- File: src/main/resources/application.properties
- Changed:
	- spring.data.mongodb.database -> spring.mongodb.database
	- spring.data.mongodb.uri -> spring.mongodb.uri

2. Kept URI password encoded and added explicit DB in URI
- File: src/main/resources/application.properties
- Password uses %40 for @
- URI points to movies-db

3. Fixed entity-to-collection mapping
- File: src/main/java/com/example/Movies/Movie.java
- Changed:
	- @Document(collection = "movies") -> @Document(collection = "movie")

## Why You Saw Empty Results
- App was reading from the wrong DB target first (local empty Mongo).
- Entity was reading from the wrong collection name second (movies instead of movie).
- Either issue can produce empty list; both were present.

## How To Verify Quickly Next Time
1. Check runtime startup logs for Mongo host.
2. Confirm collection name in @Document exactly matches Mongo collection name.
3. Run count check in mongosh for both DB and collection before debugging controller code.

## Learning Notes
- Always confirm framework version before using config key prefixes.
- Empty API output is often data-source or mapping mismatch, not controller logic.
- Validate with three checks: connection target, database name, collection name.
