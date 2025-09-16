package com.Fawry.FullStackChallenge.MoviesApp.service;

import com.Fawry.FullStackChallenge.MoviesApp.DAO.MoviesDAO;
import com.Fawry.FullStackChallenge.MoviesApp.entity.Movies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MoviesServiceImpl implements MoviesService {

    private final MoviesDAO moviesDAO;

    // Constructor DI
    @Autowired
    public MoviesServiceImpl(MoviesDAO moviesDAO) {
        this.moviesDAO = moviesDAO;
    }

    @Override
    public void save(Movies movie) {
        moviesDAO.save(movie);   // invoke DAO save
    }

    @Override
    public Movies findById(int id) {
        return moviesDAO.findById(id);   // invoke DAO findById
    }

    @Override
    public List<Movies> findAll() {
        return moviesDAO.findAll();   // invoke DAO findAll
    }

    @Override
    public void deleteById(int id) {
        moviesDAO.deleteById(id);   // invoke DAO delete
    }

    @Override
    public List<Movies> findByYear(int year) {
        return moviesDAO.findByYear(year);   // invoke DAO findByYear
    }

    @Override
    public Movies findByTitle(String title) {
        return moviesDAO.findByTitle(title);   // invoke DAO findByTitle
    }

    @Override
    public List<Movies> findByTitleContainingIgnoreCase(String keyword) {
        return moviesDAO.findByTitleContainingIgnoreCase(keyword);  // invoke DAO search by keyword
    }
}
