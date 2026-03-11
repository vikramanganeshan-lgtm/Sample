package com.example.demo.service;

import com.example.demo.dto.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl {

    @Autowired
    private UserRepository userRepository;

    public User loginByEmailOrPhone(String input, String password) {
        User user = userRepository.findByEmailAndPassword(input, password);
        if (user == null) {
            user = userRepository.findByPhoneAndPassword(input, password);
        }
        return user;
    }

    public void addUser(User user) {
        userRepository.save(user);
    }

    public List<User> getUsersAddedBy(Long addedBy) {
        return userRepository.findByAddedBy(addedBy);
    }
    
//    public List<User> getAllUsers(){
//    	return userRepository.findAll();
//    }
    
    public void deleteUser(Long id) {
        userRepository.deleteById(id);        
    }
    
    public User editUser(Long id) {
    	return userRepository.findById(id).orElse(null);
    }
    
    public void updateUser(User user) {
    	userRepository.save(user);
    }
}