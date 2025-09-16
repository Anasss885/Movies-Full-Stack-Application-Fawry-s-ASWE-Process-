package com.Fawry.FullStackChallenge.MoviesApp.DAO;

import com.Fawry.FullStackChallenge.MoviesApp.entity.Users;

import java.util.List;

public interface UsersDAO {
    void save(Users user);

    Users findById(int id);

    List<Users> findAll();

    void deleteById(int id);

    Users findByUsername(String username);

    Users findByUsernameAndPassword(String username, String password);

    List<Users> findByRole(String role);
}
