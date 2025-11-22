//package com.turfbook.model;
//
//
//import jakarta.persistence.*;
//import java.time.LocalDateTime;
//
///**
// * User entity representing the 'users' table in the database.
// */
//@Entity
//@Table(name = "users")
//public class User {
//
//    // Primary key
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long user_id;
//
//    // User details
//    @Column(name = "full_name", nullable = false, length = 100)
//    private String fullName;
//
//    @Column(nullable = false, unique = true, length = 100)
//    private String email;
//
//    // Hashed password stored securely
//    @Column(name = "password_hash", nullable = false)
//    private String passwordHash;
//
//    @Column(name = "phone_number", nullable = false, length = 15)
//    private String phoneNumber;
//
//    @Column(name = "created_at", nullable = false)
//    private LocalDateTime createdAt;
//    @Column(name = "otp")
//    private String otp;
//
//    @Column(name = "otp_expiry")
//    private LocalDateTime otpExpiry;
//    // Default constructor
//    public User() {}
//
//    // Getters and Setters
//    public Long getId() { return user_id; }
//    public void setId(Long id) { this.user_id = id; }
//
//    public String getFullName() { return fullName; }
//    public void setFullName(String fullName) { this.fullName = fullName; }
//
//    public String getEmail() { return email; }
//    public void setEmail(String email) { this.email = email; }
//
//    public String getPasswordHash() { return passwordHash; }
//    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
//
//    public String getPhoneNumber() { return phoneNumber; }
//    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
//
//    public LocalDateTime getCreatedAt() { return createdAt; }
//    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
//    
//    public String getOtp() { return otp; }
//    public void setOtp(String otp) { this.otp = otp; }
//
//    public LocalDateTime getOtpExpiry() { return otpExpiry; }
//    public void setOtpExpiry(LocalDateTime otpExpiry) { this.otpExpiry = otpExpiry; }
//}
//
//
package com.turfbook.model; // Model package

import jakarta.persistence.*; // JPA annotations
import java.time.LocalDateTime; // Date-time class

/**
 * User entity representing the 'users' table in the database.
 */
@Entity // Marks this as a JPA entity
@Table(name = "users") // Maps to users table
public class User {

    // Primary key
    @Id // Marks primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment ID
    private Long user_id; // User unique ID

    // User details
    @Column(name = "full_name", nullable = false, length = 100) // Full name column
    private String fullName; // User's full name

    @Column(nullable = false, unique = true, length = 100) // Email must be unique
    private String email; // User email

    // Hashed password stored securely
    @Column(name = "password_hash", nullable = false) // Password hash column
    private String passwordHash; // Encrypted password

    @Column(name = "phone_number", nullable = false, length = 15) // Phone number column
    private String phoneNumber; // User phone number

    @Column(name = "created_at", nullable = false) // Creation timestamp
    private LocalDateTime createdAt; // Date account was created

    @Column(name = "otp") // OTP column
    private String otp; // One-time password

    @Column(name = "otp_expiry") // OTP expiration time
    private LocalDateTime otpExpiry; // OTP expiry time

    // Default constructor
    public User() {} // No-argument constructor

    // Getters and Setters
    public Long getId() { return user_id; } // Getter for user ID
    public void setId(Long id) { this.user_id = id; } // Setter for user ID

    public String getFullName() { return fullName; } // Getter for full name
    public void setFullName(String fullName) { this.fullName = fullName; } // Setter for full name

    public String getEmail() { return email; } // Getter for email
    public void setEmail(String email) { this.email = email; } // Setter for email

    public String getPasswordHash() { return passwordHash; } // Getter for password hash
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; } // Setter for password hash

    public String getPhoneNumber() { return phoneNumber; } // Getter for phone number
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; } // Setter for phone number

    public LocalDateTime getCreatedAt() { return createdAt; } // Getter for created date
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; } // Setter for created date

    public String getOtp() { return otp; } // Getter for OTP
    public void setOtp(String otp) { this.otp = otp; } // Setter for OTP

    public LocalDateTime getOtpExpiry() { return otpExpiry; } // Getter for OTP expiry
    public void setOtpExpiry(LocalDateTime otpExpiry) { this.otpExpiry = otpExpiry; } // Setter for OTP expiry
}

