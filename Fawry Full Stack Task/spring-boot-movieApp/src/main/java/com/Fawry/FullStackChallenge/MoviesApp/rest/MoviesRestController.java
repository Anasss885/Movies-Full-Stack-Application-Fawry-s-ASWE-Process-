package com.Fawry.FullStackChallenge.MoviesApp.rest;

import com.Fawry.FullStackChallenge.MoviesApp.DAO.MoviesDAO;
import com.Fawry.FullStackChallenge.MoviesApp.entity.Movies;
import com.Fawry.FullStackChallenge.MoviesApp.service.MoviesService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MoviesRestController {
    private MoviesService moviesService;

    // using constructor injection to receive our copy from moviesDAO
    public MoviesRestController(MoviesService moviesService) {
        this.moviesService = moviesService;
    }

    //Expose our endpoint to render our list of movies

    @GetMapping("/movies")
    public List<Movies>findAll(){
        return moviesService.findAll();
    }


    @GetMapping("/movies/{id}")
    public Movies findById(@PathVariable int id) {
        Movies movie = moviesService.findById(id);
        if (movie == null) {
            throw new RuntimeException("Movie not found with id - " + id);
        }
        return movie;
    }



    @GetMapping("/movies/year/{year}")
    public List<Movies> findByYear(@PathVariable int year) {
        return moviesService.findByYear(year);
    }


    @GetMapping("/movies/title/{title}")
    public Movies findByTitle(@PathVariable String title) {
        return moviesService.findByTitle(title);
    }


    @GetMapping("/movies/search/{keyword}")
    public List<Movies> findByTitleContaining(@PathVariable String keyword) {
        return moviesService.findByTitleContainingIgnoreCase(keyword);
    }


    @PostMapping("/movies")
    public Movies addMovie(@RequestBody Movies movie) {
        movie.setId(0); // force insert instead of update
        moviesService.save(movie);
        return movie;
    }


    @PutMapping("/movies")
    public Movies updateMovie(@RequestBody Movies movie) {
        moviesService.save(movie); // merge will handle update
        return movie;
    }


    @DeleteMapping("/movies/{id}")
    public String deleteMovie(@PathVariable int id) {
        Movies tempMovie = moviesService.findById(id);

        if (tempMovie == null) {
            throw new RuntimeException("Movie not found with id - " + id);
        }

        moviesService.deleteById(id);
        return "Deleted movie with id - " + id;
    }




}
