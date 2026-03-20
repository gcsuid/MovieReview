# Learning Notes For This Spring Boot Repo

This file explains what is happening in this repository as if you are learning Spring Boot for the first time. It is specific to this project, so you can read the code and this file side by side.

## 1. What this project is

This is a backend API written with Spring Boot.

Its job is to:

- start a web server
- expose HTTP endpoints
- read and write movie data from MongoDB
- convert Java objects to JSON automatically

This repo follows a common layered structure:

- `Controller` layer: receives HTTP requests and returns HTTP responses
- `Service` layer: contains business logic
- `Repository` layer: talks to MongoDB
- `Model` layer: Java classes that represent stored data
- `Configuration` layer: setup for security and application startup

## 2. The main request flow in this repo

When a client calls:

`GET /api/v1/movies`

the flow is:

1. Spring routes the request to `MovieController`
2. `MovieController` calls `MovieService`
3. `MovieService` calls `MovieRepository`
4. `MovieRepository` fetches data from MongoDB
5. the result travels back up the chain
6. Spring converts the Java objects to JSON and sends the HTTP response

That is the basic backend flow you will see again and again in Spring Boot.

## 3. Project structure in this repo

### `MoviesApplication.java`

This is the entry point.

Important syntax:

- `@SpringBootApplication`
- `public static void main(String[] args)`
- `SpringApplication.run(...)`

Meaning:

- `@SpringBootApplication` tells Spring Boot to initialize the app
- `main(...)` is standard Java entry syntax
- `SpringApplication.run(...)` starts Spring and the embedded server

### `MovieController.java`

This is the HTTP layer.

Important syntax:

- `@RestController`
- `@RequestMapping("/api/v1/movies")`
- `@GetMapping`
- `@PathVariable`
- `ResponseEntity<T>`

Meaning:

- `@RestController` says this class handles web requests and returns JSON
- `@RequestMapping` sets a base route for all methods in the class
- `@GetMapping` maps a method to an HTTP GET request
- `@PathVariable` extracts a value from the URL
- `ResponseEntity<T>` wraps the response body plus status code

Example from this repo:

```java
@GetMapping("/{imdbId}")
public ResponseEntity<Optional<Movie>> getSingleMovie(@PathVariable String imdbId){
    return new ResponseEntity<Optional<Movie>>(movieService.singleMovie(imdbId), HttpStatus.OK);
}
```

Read this as:

- when a GET request comes to `/api/v1/movies/{someValue}`
- take the URL part and store it in `imdbId`
- call the service
- return the result with HTTP 200

### `MovieService.java`

This is the business logic layer.

Important syntax:

- `@Service`
- `@Autowired`
- normal Java methods

Meaning:

- `@Service` tells Spring this class belongs to the service layer
- `@Autowired` asks Spring to inject another bean here
- the methods themselves are plain Java, not special Spring syntax

The service layer is where you put rules and logic instead of crowding the controller.

In this repo it is still simple:

- `allMovies()` calls `movieRepository.findAll()`
- `singleMovie(imdbId)` calls `movieRepository.findMovieByImdbId(imdbId)`

### `MovieRepository.java` and `ReviewRepository.java`

These are the database access layer.

Important syntax:

- `interface`
- `extends MongoRepository<ModelType, IdType>`
- derived query methods like `findMovieByImdbId(...)`

Meaning:

- a Spring Data repository is often an interface, not a class
- Spring generates the implementation automatically at runtime
- `MongoRepository<Movie, ObjectId>` means:
  - this repository handles `Movie` documents
  - the MongoDB id type is `ObjectId`

This method:

```java
Optional<Movie> findMovieByImdbId(String imdbId);
```

is important for learning. Spring reads the method name and builds the query for you.

It interprets it roughly as:

- find a `Movie`
- where the field `imdbId` equals the passed value

This is called a derived query method.

### `Movie.java` and `Review.java`

These are model classes, also called entities or documents in MongoDB projects.

Important syntax:

- `@Document`
- `@Id`
- fields
- constructors
- Lombok annotations like `@Data`, `@NoArgsConstructor`, `@AllArgsConstructor`

Meaning:

- `@Document(collection = "...")` maps the class to a MongoDB collection
- `@Id` marks the primary key field
- each field becomes part of the MongoDB document
- Lombok generates boilerplate code during compilation

Lombok annotations in this repo:

- `@Data`: generates getters, setters, `toString`, `equals`, `hashCode`
- `@NoArgsConstructor`: generates an empty constructor
- `@AllArgsConstructor`: generates a constructor with all fields

Without Lombok, you would have to write all of that manually.

### `ReviewService.java`

This class creates a review and then updates the movie that owns that review.

Important syntax:

- constructor injection
- `reviewRepository.insert(...)`
- `MongoTemplate`
- `Query.query(...)`
- `Criteria.where(...)`
- `new Update().push(...)`

What it is doing:

1. creates a new `Review` object
2. inserts it into MongoDB
3. finds the movie with the given `imdbId`
4. pushes the new review id into the movie's `reviewIds` array

This is useful to study because it shows two different Spring Data styles:

- repository-based access for normal CRUD
- `MongoTemplate` for custom queries and updates

### `SecurityConfig.java`

This is configuration code for Spring Security.

Important syntax:

- `@Configuration`
- `@Bean`
- `SecurityFilterChain`
- fluent configuration style with lambdas

Meaning:

- `@Configuration` means this class defines beans for the application context
- `@Bean` means the return value of a method should be managed by Spring
- `SecurityFilterChain` defines how incoming requests are secured

Current behavior in this repo:

- all requests are allowed
- CSRF protection is disabled

This is common in early tutorial APIs.

### `application.properties`

This file contains configuration values instead of hardcoding them in Java.

Typical use:

- database URL
- ports
- environment-specific configuration
- feature toggles

Spring reads this file at startup.

### `MoviesApplicationTests.java`

This is a basic Spring Boot test.

Important syntax:

- `@SpringBootTest`
- `@Test`

Meaning:

- `@SpringBootTest` starts the full application context
- if Spring can create all required beans successfully, the test passes

This kind of test is often called a context load smoke test.

## 4. What annotations are and why they matter

Spring uses annotations heavily. An annotation starts with `@`.

Examples from this repo:

- `@SpringBootApplication`
- `@RestController`
- `@RequestMapping`
- `@GetMapping`
- `@PathVariable`
- `@Service`
- `@Repository`
- `@Document`
- `@Id`
- `@Configuration`
- `@Bean`

Think of annotations as instructions attached to a class, method, or field.

Examples:

- on a class: "treat this as a controller"
- on a method: "treat this as a GET endpoint"
- on a field: "this is the document id"

## 5. Java syntax that appears a lot here

### Class declaration

```java
public class MovieService {
}
```

Meaning:

- `public`: visible from other classes
- `class`: defines a class
- `MovieService`: class name

### Method declaration

```java
public List<Movie> allMovies() {
    return movieRepository.findAll();
}
```

Meaning:

- `public`: callable from other classes
- `List<Movie>`: return type
- `allMovies`: method name
- `()`: parameters go here
- `{ ... }`: method body

### Generic types

You will see things like:

- `List<Movie>`
- `Optional<Movie>`
- `ResponseEntity<List<Movie>>`

Read generics as "of type".

Examples:

- `List<Movie>` = a list of movie objects
- `Optional<Movie>` = maybe a movie exists, maybe not
- `ResponseEntity<List<Movie>>` = an HTTP response whose body contains a list of movies

### Interfaces

```java
public interface MovieRepository extends MongoRepository<Movie, ObjectId> {
}
```

An interface defines a contract. Here Spring generates the real implementation.

### Lambdas

In `SecurityConfig.java` you see:

```java
auth -> auth.anyRequest().permitAll()
```

This is a lambda expression, a short way to pass behavior into a method.

For a first-time learner, read it as:

"take `auth` and configure it so any request is permitted"

## 6. How requests are sent and returned

### Request

A client may call:

`GET /api/v1/movies`

or:

`GET /api/v1/movies/tt3915174`

These requests are matched by `@GetMapping`.

### Controller receives request

Spring matches the URL to the correct method.

Example:

- base route: `/api/v1/movies`
- method route: `/{imdbId}`
- final route: `/api/v1/movies/tt3915174`

### Service does work

The controller calls the service. The service usually:

- validates data
- calls repositories
- transforms data
- enforces business rules

### Repository fetches or stores data

The repository talks to MongoDB.

### Spring returns JSON

Because `@RestController` is used, Spring converts Java objects into JSON automatically.

If `allMovies()` returns a list of `Movie` objects, the client receives JSON.

## 7. Dependency injection in this repo

Spring creates objects called beans and wires them together for you.

Examples from this repo:

- `MovieController` needs `MovieService`
- `MovieService` needs `MovieRepository`
- `ReviewService` needs `ReviewRepository` and `MongoTemplate`

Instead of creating them manually with `new`, Spring injects them.

That is called dependency injection.

You have seen two styles already:

### Field injection

```java
@Autowired
private MovieService movieService;
```

### Constructor injection

```java
public ReviewService(ReviewRepository reviewRepository, MongoTemplate mongoTemplate) {
    this.reviewRepository = reviewRepository;
    this.mongoTemplate = mongoTemplate;
}
```

Constructor injection is generally preferred because:

- dependencies are explicit
- the object cannot exist in an invalid state
- it is easier to test

## 8. MongoDB concepts used here

This repo uses MongoDB, so some vocabulary is different from SQL projects.

MongoDB terms:

- database: contains collections
- collection: similar to a table
- document: similar to a row
- field: similar to a column

Examples in this repo:

- `Movie` is a document class
- `Review` is a document class
- `imdbId`, `title`, `genres` are document fields

`ObjectId` is MongoDB's common id type.

## 9. Current repo-specific issues worth learning from

These are useful because they show the kind of integration details that matter in Spring projects.

### 1. MongoDB property names

The properties file currently uses:

```properties
spring.mongodb.database=...
spring.mongodb.uri=...
```

In Spring Boot projects this is usually:

```properties
spring.data.mongodb.database=...
spring.data.mongodb.uri=...
```

If the prefix is wrong, Spring may fail to create the Mongo-related beans properly.

### 2. `Review` collection name

`Review.java` currently says:

```java
@Document(collection = "movies")
```

That likely does not match the intended collection for reviews.

### 3. Movie collection name

`Movie.java` uses:

```java
@Document(collection = "movie")
```

Depending on your actual MongoDB collection name, this might or might not match your data.

### 4. `reviewIds` design

`Movie.java` has:

```java
@DocumentReference
private List<String> reviewIds;
```

This mixes two ideas:

- a list of ids as strings
- Spring document references

Usually you would model one of these more consistently, for example:

- `List<String>` without `@DocumentReference`
- or `List<Review>` with `@DocumentReference`

### 5. Optional in controller response

The controller currently returns `Optional<Movie>` directly.

This works as Java syntax, but for API design it is usually cleaner to:

- return `Movie` when found
- return `404 Not Found` when missing

That is something you can improve later.

## 10. Why each layer exists

### Controller

Purpose:

- receive HTTP requests
- validate request shape at a high level
- delegate to service
- return HTTP response

Should not do too much business logic.

### Service

Purpose:

- central place for business rules
- coordinate repositories
- keep controllers thin

### Repository

Purpose:

- data access only
- database querying and persistence

### Model

Purpose:

- represent data in Java form
- map Java objects to MongoDB documents

### Configuration

Purpose:

- define app-wide setup such as security and bean creation

## 11. How to read Spring code without getting lost

Use this order:

1. start at the endpoint in the controller
2. see which service method it calls
3. open that service method
4. see which repository method it calls
5. open the model class to understand the data shape
6. check `application.properties` and config classes if behavior depends on setup

This makes Spring code much easier to follow.

## 12. Common syntax patterns you should recognize

### Annotation above a class

```java
@Service
public class MovieService {
}
```

This means the class has a Spring role.

### Annotation above a method

```java
@GetMapping
public ResponseEntity<List<Movie>> allMovies() {
    return ResponseEntity.ok(movieService.allMovies());
}
```

This means the method is tied to a request mapping.

### Fluent API

```java
http
    .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
    .csrf(csrf -> csrf.disable());
```

This is method chaining. Each call returns an object that allows the next call.

### Static factory methods

```java
ResponseEntity.ok(...)
Query.query(...)
```

These are methods called on the class itself instead of an object instance.

## 13. What happens automatically in Spring Boot

Spring Boot saves you from writing lots of setup code manually.

Examples:

- scanning for annotated classes
- creating controller, service, and repository beans
- starting the embedded server
- mapping JSON to Java and Java to JSON
- integrating with MongoDB based on dependencies and properties

This is why Spring code can look "magical" at first. A lot happens because of conventions, annotations, and auto-configuration.

## 14. First improvements to learn next

If you want to keep learning from this exact repo, the next good topics are:

1. constructor injection everywhere instead of field injection
2. `@PostMapping` for creating reviews from HTTP requests
3. DTOs for request and response bodies
4. proper error handling with `404` and `400`
5. cleaning up Mongo mapping consistency between `Movie` and `Review`
6. testing controller, service, and repository layers separately

## 15. A compact mental model

If Spring Boot feels overwhelming, use this simplified model:

- annotations tell Spring what a class or method is for
- Spring creates the objects and connects them together
- controllers receive HTTP
- services contain logic
- repositories talk to the database
- models represent data
- configuration classes define app behavior

That is most of the project in one view.

## 16. How to study this repo actively

A practical learning method:

1. open `MovieController.java`
2. trace one endpoint end-to-end
3. write down what each annotation does
4. compare the Java object fields with the MongoDB document fields
5. change one small thing and run the app again

The fastest learning comes from tracing one request path at a time.

## 17. Final note

This repo is a good beginner Spring Boot API because it is small enough to follow. Do not worry if the syntax feels unusual right now. The main things to get comfortable with first are:

- annotations
- dependency injection
- request mapping
- service/repository layering
- automatic JSON conversion
- MongoDB model mapping

Once these click, most Spring Boot tutorials become much easier to read.
