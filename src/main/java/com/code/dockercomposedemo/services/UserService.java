package com.code.dockercomposedemo.services;

import com.code.dockercomposedemo.entities.User;
import com.code.dockercomposedemo.repositories.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User fetchUserById(Integer id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }
    public User saveUser(User user) {
        return userRepository.save(user);
    }
}
