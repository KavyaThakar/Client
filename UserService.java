package org.example.service;

import org.example.model.User;
import org.example.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;

    public List<User> getAllUsers() {
        return repo.findAll();
    }

    public Optional<User> getUserById(String id) {
        return repo.findById(id);
    }

    public void deleteUser(String id) {
        repo.deleteById(id);
    }

    public boolean userExists(String id) {
        return repo.existsById(id);
    }
}
