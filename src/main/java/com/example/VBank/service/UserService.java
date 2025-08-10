package com.example.VBank.service;

import java.util.List;

import com.example.VBank.entity.User;

public interface UserService {
    User saveUser(User user);
    List<User> getAllUser();
    User getUserById(Long id);
    void deleteUserById(Long id);
    User getUserByAccNumber(String accNumber);
}
