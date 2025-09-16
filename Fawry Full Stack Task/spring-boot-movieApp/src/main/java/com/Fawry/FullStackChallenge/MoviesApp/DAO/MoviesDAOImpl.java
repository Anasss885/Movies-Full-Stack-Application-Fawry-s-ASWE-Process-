package com.Fawry.FullStackChallenge.MoviesApp.DAO;


import com.Fawry.FullStackChallenge.MoviesApp.entity.Movies;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MoviesDAOImpl implements MoviesDAO {
    //define field for entity manager
    private EntityManager entityManager;

    //set up the constructor injection
    @Autowired
    public MoviesDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    @Transactional
    public void save(Movies movie) {
        // saveOrUpdate (Hibernate equivalent)
        entityManager.merge(movie);
    }

    @Override
    public Movies findById(int id) {
        return entityManager.find(Movies.class, id);
    }

    @Override
    @Transactional
    public void deleteById(int id) {
        Movies movie = entityManager.find(Movies.class, id);
        if (movie != null) {
            entityManager.remove(movie);
        }
    }


    @Override
    public List<Movies> findByYear(int year) {
        TypedQuery<Movies> query = entityManager.createQuery(
                "FROM Movies m WHERE m.year = :year", Movies.class);
        query.setParameter("year", year);

        return query.getResultList();
    }

    @Override
    public Movies findByTitle(String title) {
        TypedQuery<Movies> query = entityManager.createQuery(
                "FROM Movies m WHERE m.title = :title", Movies.class);
        query.setParameter("title", title);

        List<Movies> result = query.getResultList();
        return result.isEmpty() ? null : result.get(0);
    }

    @Override
    public List<Movies> findByTitleContainingIgnoreCase(String keyword) {
        TypedQuery<Movies> query = entityManager.createQuery(
                "FROM Movies m WHERE LOWER(m.title) LIKE LOWER(:keyword)", Movies.class);
        query.setParameter("keyword", "%" + keyword + "%");

        return query.getResultList();
    }

    @Override
    public List<Movies> findAll() {
        return entityManager.createQuery("from Movies", Movies.class).getResultList();

    }
}
