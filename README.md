MoviesApp – FullStack Challenge
Overview

MoviesApp is a Full-Stack Application built with:

Backend: Spring Boot + Spring Security + JPA/Hibernate + MySQL

Frontend: Angular (simple UI to interact with the APIs)

Integration: OMDb API (to fetch movie data online)

The application allows users to:

Browse movies.

Search movies (locally or from OMDb).

Login using Basic Authentication with username and password.

Role-based access control:

ADMIN: Can add, update, and delete movies.

USER: Can only browse movies.

Tech Stack

Spring Boot 3 (REST APIs, Security, Service Layer)

Spring Data JPA + Hibernate (ORM)

MySQL (Database)

Angular 17+ (Frontend)

OMDb API (External movie data source)

Postman (API testing)

Project Structure
MoviesApp/
│── src/main/java/com/Fawry/FullStackChallenge/MoviesApp/
│   ├── entity/          # Entities (Movies, Users, Ratings)
│   ├── dao/             # DAO layer (database access)
│   ├── service/         # Service layer (business logic)
│   ├── rest/            # REST Controllers
│   ├── security/        # Spring Security Config + UserDetailsService
│   └── MoviesApp.java   # Main Application class
│
│── src/main/resources/
│   ├── application.properties   # DB and Security configs
│
└── README.md

Authentication & Authorization

Basic Authentication using Spring Security.

Users are stored in the database (users table) with role: ADMIN or USER.

Role-based access:

GET /api/movies/** → Public

POST /api/movies/**, PUT /api/movies/**, DELETE /api/movies/** → Admin only

GET /api/users/** → Available for both ADMIN and USER

API Endpoints
Movies
Method	Endpoint	Role	Description
GET	/api/movies	Public	Get all movies
GET	/api/movies/{id}	Public	Get movie by ID
GET	/api/movies/year/{year}	Public	Get movies by year
GET	/api/movies/title/{title}	Public	Get movie by title
GET	/api/movies/search/{keyword}	Public	Search movies locally by keyword
POST	/api/movies	ADMIN	Add new movie
PUT	/api/movies	ADMIN	Update movie
DELETE	/api/movies/{id}	ADMIN	Delete movie
OMDb Integration
Method	Endpoint	Description
GET	/api/movies/searchOmdb/{title}	Search movies from OMDb API
GET	/api/movies/omdb/{imdbId}	Get single movie from OMDb API
Users
Method	Endpoint	Role	Description
GET	/api/users	ADMIN, USER	List all users
POST	/api/users	ADMIN, USER	Add new user
Angular Frontend
Steps to run:

Create a new Angular project:

ng new movies-app-ui
cd movies-app-ui


Generate components:

ng generate component components/login
ng generate component components/movies-list
ng generate component components/movie-details
ng generate component components/add-movie


Setup HttpClientModule in app.module.ts.

Create a service for movies:

ng generate service services/movie


Example integration in movies-list component:

this.http.get('http://localhost:8080/api/movies')
    .subscribe(data => this.movies = data);


Run Angular app:

ng serve --open


The UI will be available at:
http://localhost:4200

How to Run the Backend

Clone the repository.

Setup MySQL database:

create database moviesdb;


Update application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/moviesdb
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update


Run the Spring Boot application:

mvn spring-boot:run


Backend will be available at:
http://localhost:8080


Dockerize the project for deployment.

Would you like me to also prepare a shorter "lite" version of this README (just quick instructions) so you can use it if the company doesn’t want a long one?
