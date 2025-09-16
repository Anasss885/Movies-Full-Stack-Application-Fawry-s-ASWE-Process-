package com.Fawry.FullStackChallenge.MoviesApp.service;

import com.Fawry.FullStackChallenge.MoviesApp.DAO.UsersDAO;
import com.Fawry.FullStackChallenge.MoviesApp.entity.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsersServiceImpl implements UsersService {

    private final UsersDAO usersDAO;

    // Constructor DI
    @Autowired
    public UsersServiceImpl(UsersDAO usersDAO) {
        this.usersDAO = usersDAO;
    }

    @Override
    public void save(Users user) {
        usersDAO.save(user);   // invoke DAO save
    }

    @Override
    public Users findById(int id) {
        return usersDAO.findById(id);   // invoke DAO findById
    }

    @Override
    public List<Users> findAll() {
        return usersDAO.findAll();   // invoke DAO findAll
    }

    @Override
    public void deleteById(int id) {
        usersDAO.deleteById(id);   // invoke DAO delete
    }

    @Override
    public Users findByUsername(String username) {
        return usersDAO.findByUsername(username);   // invoke DAO findByUsername
    }

    @Override
    public Users findByUsernameAndPassword(String username, String password) {
        return usersDAO.findByUsernameAndPassword(username, password);   // invoke DAO login-like query
    }

    @Override
    public List<Users> findByRole(String role) {
        return usersDAO.findByRole(role);   // invoke DAO findByRole
    }
}
