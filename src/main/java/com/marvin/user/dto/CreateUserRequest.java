package com.marvin.user.dto;

import jakarta.validation.constraints.*;


public class CreateUserRequest {
    @NotBlank
    private String username;
    @Email
    private String email;
    @Size(min = 6)
    private String password;

    public CreateUserRequest() {
    }

    public CreateUserRequest(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }

    // Getters & Setters

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

