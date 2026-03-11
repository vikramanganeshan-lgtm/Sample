package com.example.demo.service;

import com.example.demo.dto.User;
import java.util.List;

public interface UserService {
    User login(String emailOrPhone, String password);
    List<User> getUsersAddedBy(Long userId);
    void addUser(User user);
}