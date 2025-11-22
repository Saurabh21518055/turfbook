//package com.turfbook.service;
//
////package com.turfbooking.service; // Defines the package where this service class resides
//
//import com.turfbook.dto.RegisterUserDto; // Imports the DTO used for transferring user registration data
//import com.turfbook.dto.ResetPasswordRequestDto;
//import com.turfbook.exception.UserAlreadyExistsException; // Imports a custom exception for duplicate user registration attempts
//import com.turfbook.model.User; // Imports the User entity class representing the database table
//import com.turfbook.repository.UserRepository; // Imports the repository interface for user database operations
//import com.turfbook.util.EmailService; // Imports a utility class for sending emails
//
//import jakarta.validation.Valid;
//
//import org.springframework.beans.factory.annotation.Autowired; // Imports annotation for dependency injection
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // Imports password encoder for secure hashing
//import org.springframework.stereotype.Service; // Marks this class as a Spring service component
//import org.springframework.transaction.annotation.Transactional; // Ensures database operations run within a transaction
//
//import java.time.LocalDateTime; // Imports LocalDateTime to store timestamps
//import java.util.Optional;
//import java.util.Random;
//
///**
// * Service layer containing business logic for user registration.
// */
//@Service // Marks this class as a Spring-managed service
//public class UserService {
//
//    @Autowired // Injects an instance of UserRepository
//    private UserRepository userRepository;
//
//    @Autowired // Injects an instance of EmailService
//    private EmailService emailService;
//
//    @Autowired // Injects an instance of BCryptPasswordEncoder for hashing passwords
//    private BCryptPasswordEncoder passwordEncoder;
//
//    /**
//     * Registers a new user, ensuring email uniqueness and sending welcome email.
//     */
//    @Transactional // Ensures all DB operations complete successfully or rollback on failure
//    public User registerUser(RegisterUserDto dto) {
//
//        // 1️⃣ Check if a user with the given email already exists in the database
//        User existingUser = userRepository.findByEmail(dto.getEmail()).orElse(null);
//
//        if (existingUser != null) {
//            // Email already registered → stop registration and throw custom exception
//            throw new UserAlreadyExistsException("❌ Email already registered: " + dto.getEmail());
//        } else {
//            // 2️⃣ Hash the user’s password before saving to ensure security
//            String hashedPassword = passwordEncoder.encode(dto.getPassword());
//
//            // 3️⃣ Create a new User object and populate it with data from the DTO
//            User newUser = new User();
//            newUser.setFullName(dto.getFullName());
//            newUser.setEmail(dto.getEmail());
//            newUser.setPasswordHash(hashedPassword);
//            newUser.setPhoneNumber(dto.getPhoneNumber());
//            newUser.setCreatedAt(LocalDateTime.now()); // Set current time as account creation time
//
//            // 4️⃣ Save the new user record in the database
//            User savedUser = userRepository.save(newUser);
//
//            // 5️⃣ Send a welcome email to the newly registered user
//            emailService.sendWelcomeEmail(savedUser.getEmail(), savedUser.getFullName());
//
//            // 6️⃣ Return the saved user entity to the controller
//            return savedUser;
//        }
//    }
// // Ensures all DB updates are atomic
//    @Transactional
//    public void generateOtpAndSendEmail(String email) {
//        // Look up user by email
//        Optional<User> optionalUser = userRepository.findByEmail(email);
//
//        // If user exists
//        if (optionalUser.isPresent()) {
//            User user = optionalUser.get();
//
//            // Generate random 6-digit OTP
//            String rawOtp = String.valueOf(100000 + new Random().nextInt(900000));
//
//            // Hash the OTP before saving (never store plain OTP)
//            String hashedOtp = passwordEncoder.encode(rawOtp);
//
//            // Save hashed OTP + expiry to DB
//            user.setOtp(hashedOtp);
//            user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));
//            userRepository.save(user);
//
//            // Send only the raw OTP in the email (user needs to see this)
//            String subject = "Your OTP for Password Reset";
//            String body = "Your OTP is: " + rawOtp + ". It is valid for 5 minutes.";
//            emailService.sendEmail(user.getEmail().trim(), subject, body);
//        }
//
//        // If user not found → do nothing (to prevent user enumeration)
//    }
//
// // Verify OTP and reset password
//    @Transactional
//    public boolean verifyOtpAndResetPassword(ResetPasswordRequestDto request) {
//        // Find user by email
//        Optional<User> optionalUser = userRepository.findByEmail(request.getEmail());
//        if (optionalUser.isEmpty()) return false;
//
//        User user = optionalUser.get();
//
//        // Check if OTP and expiry exist
//        if (user.getOtp() == null || user.getOtpExpiry() == null) return false;
//
//        // Check if OTP expired
//        if (LocalDateTime.now().isAfter(user.getOtpExpiry())) return false;
//
//        // Verify OTP hash (compare entered OTP with stored hashed OTP)
//        boolean otpMatches = passwordEncoder.matches(request.getOtp(), user.getOtp());
//        if (!otpMatches) return false;
//
//        // OTP valid → reset password
//        String hashedPassword = passwordEncoder.encode(request.getNewPassword());
//        user.setPasswordHash(hashedPassword);
//
//        // Clear OTP and expiry
//        user.setOtp(null);
//        user.setOtpExpiry(null);
//
//        // Save updated record
//        userRepository.save(user);
//        return true;
//    }
//    
//    public boolean login(String email, String password) {
//        User user = userRepository.findByEmail(email).orElse(null);
//
//        if (user == null) {
//            return false; // User not found
//        }
//
//        // Compare raw password with hashed password
//        return passwordEncoder.matches(password, user.getPasswordHash());
//    }
//
//
//
//}
package com.turfbook.service; // Service layer package

import com.turfbook.dto.RegisterUserDto; // DTO for user registration
import com.turfbook.dto.ResetPasswordRequestDto; // DTO for reset password
import com.turfbook.exception.UserAlreadyExistsException; // Custom exception for duplicate users
import com.turfbook.model.User; // User entity
import com.turfbook.repository.UserRepository; // Repository for DB operations
import com.turfbook.util.EmailService; // Service to send emails

import jakarta.validation.Valid; // Validation support

import org.springframework.beans.factory.annotation.Autowired; // Dependency injection
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // Password hashing
import org.springframework.stereotype.Service; // Marks this as a service class
import org.springframework.transaction.annotation.Transactional; // Ensures atomic DB operations

import java.time.LocalDateTime; // For timestamps
import java.util.Optional; // For optional values
import java.util.Random; // To generate OTPs

/**
 * Service layer containing business logic for user registration.
 */
@Service // Marks the class as a Spring-managed service
public class UserService {

    @Autowired // Inject repository into service
    private UserRepository userRepository;

    @Autowired // Inject email service
    private EmailService emailService;

    @Autowired // Inject password encoder
    private BCryptPasswordEncoder passwordEncoder;

    /**
     * Registers a new user.
     */
    @Transactional // Ensures all DB operations happen as a single unit
    public User registerUser(RegisterUserDto dto) {

        User existingUser = userRepository.findByEmail(dto.getEmail()).orElse(null); // Check if email exists

        if (existingUser != null) { // If email already registered
            throw new UserAlreadyExistsException("❌ Email already registered: " + dto.getEmail()); // Throw error
        } else {

            String hashedPassword = passwordEncoder.encode(dto.getPassword()); // Hash password

            User newUser = new User(); // Create new user object
            newUser.setFullName(dto.getFullName()); // Set name
            newUser.setEmail(dto.getEmail()); // Set email
            newUser.setPasswordHash(hashedPassword); // Set hashed password
            newUser.setPhoneNumber(dto.getPhoneNumber()); // Set phone
            newUser.setCreatedAt(LocalDateTime.now()); // Set account creation time

            User savedUser = userRepository.save(newUser); // Save user in database

            emailService.sendWelcomeEmail(savedUser.getEmail(), savedUser.getFullName()); // Send welcome email

            return savedUser; // Return saved user
        }
    }

    @Transactional // Ensures DB consistency during OTP generation
    public void generateOtpAndSendEmail(String email) {

        Optional<User> optionalUser = userRepository.findByEmail(email); // Find user by email

        if (optionalUser.isPresent()) { // If user exists
            User user = optionalUser.get(); // Get user

            String rawOtp = String.valueOf(100000 + new Random().nextInt(900000)); // Generate 6-digit OTP

            String hashedOtp = passwordEncoder.encode(rawOtp); // Hash OTP

            user.setOtp(hashedOtp); // Save hashed OTP
            user.setOtpExpiry(LocalDateTime.now().plusMinutes(5)); // Set expiry time
            userRepository.save(user); // Update user in DB

            String subject = "Your OTP for Password Reset"; // Email subject
            String body = "Your OTP is: " + rawOtp + ". It is valid for 5 minutes."; // Email body
            emailService.sendEmail(user.getEmail().trim(), subject, body); // Send email
        }

        // If user does NOT exist → do nothing (security measure)
    }

    @Transactional // Atomic password reset process
    public boolean verifyOtpAndResetPassword(ResetPasswordRequestDto request) {

        Optional<User> optionalUser = userRepository.findByEmail(request.getEmail()); // Lookup user
        if (optionalUser.isEmpty()) return false; // User not found

        User user = optionalUser.get(); // Get user details

        if (user.getOtp() == null || user.getOtpExpiry() == null) return false; // No OTP found

        if (LocalDateTime.now().isAfter(user.getOtpExpiry())) return false; // OTP expired

        boolean otpMatches = passwordEncoder.matches(request.getOtp(), user.getOtp()); // Compare OTP
        if (!otpMatches) return false; // Wrong OTP

        String hashedPassword = passwordEncoder.encode(request.getNewPassword()); // Hash new password
        user.setPasswordHash(hashedPassword); // Save new password

        user.setOtp(null); // Clear OTP
        user.setOtpExpiry(null); // Clear expiry

        userRepository.save(user); // Update DB
        return true; // Password reset successful
    }

    public boolean login(String email, String password) {

        User user = userRepository.findByEmail(email).orElse(null); // Find user by email

        if (user == null) {
            return false; // No user found
        }

        return passwordEncoder.matches(password, user.getPasswordHash()); // Compare passwords
    }

}
