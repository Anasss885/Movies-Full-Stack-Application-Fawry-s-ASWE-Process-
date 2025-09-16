package com.Fawry.FullStackChallenge.MoviesApp.DAO;

import com.Fawry.FullStackChallenge.MoviesApp.entity.Movies;

import java.util.List;

public interface MoviesDAO {

     void save(Movies movie);

    Movies findById(int id);

    List<Movies> findAll();

    void deleteById(int id);

   // Movies findByImdbId(String imdbId);

    List<Movies> findByYear(int year);

   Movies findByTitle(String title);

   List<Movies> findByTitleContainingIgnoreCase(String keyword);
}
