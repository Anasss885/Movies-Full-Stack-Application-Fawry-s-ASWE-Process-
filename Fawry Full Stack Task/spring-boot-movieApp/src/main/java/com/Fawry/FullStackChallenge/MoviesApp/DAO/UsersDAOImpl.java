package com.Fawry.FullStackChallenge.MoviesApp.DAO;


import com.Fawry.FullStackChallenge.MoviesApp.entity.Movies;
import com.Fawry.FullStackChallenge.MoviesApp.entity.Users;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UsersDAOImpl implements UsersDAO {

    private EntityManager entityManager;

    //set up the constructor injection
    @Autowired
    public UsersDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }
    @Override
    @Transactional
    public void save(Users user) {
        entityManager.merge(user); // merge works for insert & update
    }

    @Override
    public Users findById(int id) {
        return entityManager.find(Users.class, id);
    }

    @Override
    @Transactional
    public void deleteById(int id) {
        Users user = entityManager.find(Users.class, id);
        if (user != null) {
            entityManager.remove(user);
        }
    }

    @Override
    public Users findByUsername(String username) {
        TypedQuery<Users> query = entityManager.createQuery(
                "FROM Users WHERE lower(username) = :username", Users.class);
        query.setParameter("username", username.toLowerCase());
        List<Users> users = query.getResultList();
        return users.isEmpty() ? null : users.get(0);
    }

    @Override
    public Users findByUsernameAndPassword(String username, String password) {
        TypedQuery<Users> query = entityManager.createQuery(
                "FROM Users WHERE lower(username) = :username AND password = :password", Users.class);
        query.setParameter("username", username.toLowerCase());
        query.setParameter("password", password);
        List<Users> users = query.getResultList();
        return users.isEmpty() ? null : users.get(0);
    }

    @Override
    public List<Users> findByRole(String role) {
        TypedQuery<Users> query = entityManager.createQuery(
                "FROM Users WHERE lower(role) = :role", Users.class);
        query.setParameter("role", role.toLowerCase());
        return query.getResultList();
    }


    @Override
    public List<Users> findAll() {
         return entityManager.createQuery("from Users", Users.class).getResultList();
    }



}
