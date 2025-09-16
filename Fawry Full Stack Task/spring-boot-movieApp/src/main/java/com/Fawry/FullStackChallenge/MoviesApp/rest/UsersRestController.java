package com.Fawry.FullStackChallenge.MoviesApp.rest;

import com.Fawry.FullStackChallenge.MoviesApp.DAO.UsersDAO;
import com.Fawry.FullStackChallenge.MoviesApp.entity.Users;
import com.Fawry.FullStackChallenge.MoviesApp.service.UsersService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UsersRestController {

    private UsersService usersService;

    // exposing our constructor injection
    public UsersRestController(UsersService usersService) {
        this.usersService = usersService;
    }

    // GET all users
    @GetMapping("/users")
    public List<Users> findAll() {
        return usersService.findAll();
    }

    // GET user by id
    @GetMapping("/users/{id}")
    public Users findById(@PathVariable int id) {
        Users user = usersService.findById(id);
        if (user == null) {
            throw new RuntimeException("User not found with id - " + id);
        }
        return user;
    }

    // GET user by username
    @GetMapping("/users/username/{username}")
    public Users findByUsername(@PathVariable String username) {
        return usersService.findByUsername(username);
    }

    // GET user by username + password (login simulation)
    @GetMapping("/users/login")
    public Users findByUsernameAndPassword(@RequestParam String username, @RequestParam String password) {
        Users user = usersService.findByUsernameAndPassword(username, password);
        if (user == null) {
            throw new RuntimeException("Invalid username or password!");
        }
        return user;
    }

    // GET users by role
    @GetMapping("/users/role/{role}")
    public List<Users> findByRole(@PathVariable String role) {
        return usersService.findByRole(role);
    }

    // POST - add user
    @PostMapping("/users")
    public Users addUser(@RequestBody Users user) {
        user.setId(0); // force insert
        usersService.save(user);
        return user;
    }

    // PUT - update user
    @PutMapping("/users")
    public Users updateUser(@RequestBody Users user) {
        usersService.save(user);
        return user;
    }

    // DELETE - delete by id
    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable int id) {
        Users tempUser = usersService.findById(id);
        if (tempUser == null) {
            throw new RuntimeException("User not found with id - " + id);
        }
        usersService.deleteById(id);
        return "Deleted user with id - " + id;
    }
}
