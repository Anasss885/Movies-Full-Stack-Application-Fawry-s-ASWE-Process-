package com.Fawry.FullStackChallenge.MoviesApp.service;

import com.Fawry.FullStackChallenge.MoviesApp.entity.Movies;

import java.util.List;

public interface MoviesService {
    void save(Movies movie);
    Movies findById(int id);

    List<Movies> findAll();

    void deleteById(int id);

    // Movies findByImdbId(String imdbId);

    List<Movies> findByYear(int year);

    Movies findByTitle(String title);

    List<Movies> findByTitleContainingIgnoreCase(String keyword);
}
