package com.jcb.management.webbasedjcbmanagementsystem.service;

import com.jcb.management.webbasedjcbmanagementsystem.model.User;
import com.jcb.management.webbasedjcbmanagementsystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // New User Register
    public User registerUser(User user) {
        return userRepository.save(user);
    }

    // Get All Users 
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    //finding user by id
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    // Getting a User by Email (for Login)
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
