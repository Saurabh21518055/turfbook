package com.turfbook.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class ForgetPasswordRequestDto {

    @Email(message = "Provide a valid email")
    @NotBlank(message = "Email is required")
    private String email;

    // Getter & Setter
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
