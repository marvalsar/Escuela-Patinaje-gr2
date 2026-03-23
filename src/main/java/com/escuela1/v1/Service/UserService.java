package com.escuela1.v1.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.escuela1.v1.Model.UserModel;
import com.escuela1.v1.Repository.UserRepository;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    public List<UserModel> getAllUsers() {
        return userRepository.findAll();
    }   
}
