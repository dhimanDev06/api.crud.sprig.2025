package org.api.crud.example.api.crud.sprig._5.service;

import org.api.crud.example.api.crud.sprig._5.entity.User;
import org.api.crud.example.api.crud.sprig._5.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo){
        this.repo = repo;
    }

    public List<User> getAllUsers() { return repo.findAll(); }

    public User getUserById(Long id) { return repo.findById(id).orElseThrow(); }

    public User createUser(User user) { return repo.save(user); }

    public User updateUser(Long id, User user) {
        User existing = repo.findById(id).orElseThrow();
        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
//        existing.setCity(user.getCity());
        return repo.save(existing);
    }

    public void deleteUser(Long id) { repo.deleteById(id); }
}
