package com.demo.service;

import com.demo.entity.User;
import com.demo.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public List<User> getAll() {
        return repo.findAllUsers();
    }

    @Transactional
    public User create(User user) {
        repo.persist(user);
        return user;
    }

    public User getById(long id) {
        return repo.findById(id);
    }
}