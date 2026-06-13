package com.learn.weather_service.dto;

import lombok.Data;

/**
 * A simple POJO to accept username and password from user
 */
@Data
public class AuthRequest {
    private String username;
    private String password;
}
