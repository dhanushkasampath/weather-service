package com.learn.weather_service.dto;

import com.learn.weather_service.enums.Role;
import lombok.Data;

@Data
public class RegisterUserRequest {

    private String username;
    private String password;
    private Role role;
}
