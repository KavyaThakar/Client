package org.example.controller;

import org.example.model.User;
import org.example.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserRepo repo;
    @GetMapping
    public List<User> getAllUsers() {
        return repo.findAll();
    }
    @GetMapping("/{id}")
    public User getUserById(@PathVariable String id) {
        System.out.println("Received ID: " + id);
        Optional<User> user = repo.findById(id);
        if (user.isPresent()) {
            System.out.println("User found: " + user.get().getName());
            return user.get();
        } else {
            System.out.println("User not found with ID: " + id);
            return null;
        }
    }
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable String id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "User with ID " + id + " deleted successfully";
        } else {
            return "User not found with ID: " + id;
        }
    }
}