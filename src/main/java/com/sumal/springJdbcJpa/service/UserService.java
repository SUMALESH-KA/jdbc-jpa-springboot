package com.sumal.springJdbcJpa.service;


import com.sumal.springJdbcJpa.model.UserProfile;
import com.sumal.springJdbcJpa.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean register(UserProfile user) {
        return userRepository.save(user);
    }

    public UserProfile login(String email, String password) {
        return userRepository.findByEmailAndPassword(email, password);
    }

    public UserProfile getUserById(String id) {
        return userRepository.findById(id);
    }

    public List<UserProfile> getAllUsers() {
        return userRepository.findAll();
    }
}
