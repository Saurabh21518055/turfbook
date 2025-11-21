package com.turfbook.dto;
//
//public class LoginResponseDto {
//    private String email;
//    private String role;
//
//    // Constructor
//    public LoginResponseDto(String email, String role) {
//        this.email = email;
//        this.role = role;
//    }
//
//    // Getters & Setters
//    public String getEmail() { return email; }
//    public String getRole() { return role; }
//}


//package com.turfbook.dto;
//
//public class LoginResponseDto {
//    private String email;
//    private String role;
//    private String token; // can be JWT or session token
//
//    // Constructor
//    public LoginResponseDto(String email, String role, String token) {
//        this.email = email;
//        this.role = role;
//        this.token = token;
//    }
//
//    // Getters & Setters
//    public String getEmail() { return email; }
//    public String getRole() { return role; }
//    public String getToken() { return token; }
//}
//------
//package com.turfbook.dto;

public class LoginResponseDto {
    private String email;
    private String role;
    private String token;

    // Constructor
    public LoginResponseDto(String email, String role, String token) {
        this.email = email;
        this.role = role;
        this.token = token;
    }

    // Getters and Setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
