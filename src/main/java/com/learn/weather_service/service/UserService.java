package com.learn.weather_service.service;

import com.learn.weather_service.dto.RegisterUserRequest;
import com.learn.weather_service.dto.UserResponse;
import com.learn.weather_service.entity.Users;
import com.learn.weather_service.repository.UserDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserDetailsRepository userDetailsRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserResponse registerUser(RegisterUserRequest request){
        // check if user already exist
        if(userDetailsRepository.findByUsername(request.getUsername()).isPresent()){
            throw new RuntimeException("User Already Exists");
        }
        // encode the password
        Users users = new Users();
        users.setUsername(request.getUsername());
        users.setRole(request.getRole());
        users.setPassword(passwordEncoder.encode(request.getPassword()));
        // save user
        Users savedUser = userDetailsRepository.save(users);
        return new UserResponse(savedUser.getId(), savedUser.getUsername(), savedUser.getRole().name());
    }
}
