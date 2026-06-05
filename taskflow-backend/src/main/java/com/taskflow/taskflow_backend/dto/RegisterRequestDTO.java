package com.taskflow.taskflow_backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequestDTO {

    @NotBlank(message = "Username is required")
    private String username;

    @Email(message = "Invalid email format")
    @NotBlank(message = "email is required")
    private String email;

    @Size(min = 5,  message = "Password must be atleast 5 characters")
    private String password;

    // Default Constructor
    public RegisterRequestDTO() {
    }

    public @NotBlank(message = "Username is required") String getUsername() {
        return username;
    }

    public void setUsername(@NotBlank(message = "Username is required") String username) {
        this.username = username;
    }

    public @Email(message = "Invalid email format") @NotBlank(message = "email is required") String getEmail() {
        return email;
    }

    public void setEmail(@Email(message = "Invalid email format") @NotBlank(message = "email is required") String email) {
        this.email = email;
    }

    public @Size(min = 5, message = "Password must be atleast 5 characters") String getPassword() {
        return password;
    }

    public void setPassword(@Size(min = 5, message = "Password must be atleast 5 characters") String password) {
        this.password = password;
    }
}
