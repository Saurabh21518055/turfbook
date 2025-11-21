package com.turfbook.service;

//package com.turfbooking.service; // Defines the package where this service class resides

import com.turfbook.dto.RegisterUserDto; // Imports the DTO used for transferring user registration data
import com.turfbook.dto.ResetPasswordRequestDto;
import com.turfbook.exception.UserAlreadyExistsException; // Imports a custom exception for duplicate user registration attempts
import com.turfbook.model.User; // Imports the User entity class representing the database table
import com.turfbook.repository.UserRepository; // Imports the repository interface for user database operations
import com.turfbook.util.EmailService; // Imports a utility class for sending emails

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired; // Imports annotation for dependency injection
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // Imports password encoder for secure hashing
import org.springframework.stereotype.Service; // Marks this class as a Spring service component
import org.springframework.transaction.annotation.Transactional; // Ensures database operations run within a transaction

import java.time.LocalDateTime; // Imports LocalDateTime to store timestamps
import java.util.Optional;
import java.util.Random;

/**
 * Service layer containing business logic for user registration.
 */
@Service // Marks this class as a Spring-managed service
public class UserService {

    @Autowired // Injects an instance of UserRepository
    private UserRepository userRepository;

    @Autowired // Injects an instance of EmailService
    private EmailService emailService;

    @Autowired // Injects an instance of BCryptPasswordEncoder for hashing passwords
    private BCryptPasswordEncoder passwordEncoder;

    /**
     * Registers a new user, ensuring email uniqueness and sending welcome email.
     */
    @Transactional // Ensures all DB operations complete successfully or rollback on failure
    public User registerUser(RegisterUserDto dto) {

        // 1️⃣ Check if a user with the given email already exists in the database
        User existingUser = userRepository.findByEmail(dto.getEmail()).orElse(null);

        if (existingUser != null) {
            // Email already registered → stop registration and throw custom exception
            throw new UserAlreadyExistsException("❌ Email already registered: " + dto.getEmail());
        } else {
            // 2️⃣ Hash the user’s password before saving to ensure security
            String hashedPassword = passwordEncoder.encode(dto.getPassword());

            // 3️⃣ Create a new User object and populate it with data from the DTO
            User newUser = new User();
            newUser.setFullName(dto.getFullName());
            newUser.setEmail(dto.getEmail());
            newUser.setPasswordHash(hashedPassword);
            newUser.setPhoneNumber(dto.getPhoneNumber());
            newUser.setCreatedAt(LocalDateTime.now()); // Set current time as account creation time

            // 4️⃣ Save the new user record in the database
            User savedUser = userRepository.save(newUser);

            // 5️⃣ Send a welcome email to the newly registered user
            emailService.sendWelcomeEmail(savedUser.getEmail(), savedUser.getFullName());

            // 6️⃣ Return the saved user entity to the controller
            return savedUser;
        }
    }
 // Ensures all DB updates are atomic
    @Transactional
    public void generateOtpAndSendEmail(String email) {
        // Look up user by email
        Optional<User> optionalUser = userRepository.findByEmail(email);

        // If user exists
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();

            // Generate random 6-digit OTP
            String rawOtp = String.valueOf(100000 + new Random().nextInt(900000));

            // Hash the OTP before saving (never store plain OTP)
            String hashedOtp = passwordEncoder.encode(rawOtp);

            // Save hashed OTP + expiry to DB
            user.setOtp(hashedOtp);
            user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));
            userRepository.save(user);

            // Send only the raw OTP in the email (user needs to see this)
            String subject = "Your OTP for Password Reset";
            String body = "Your OTP is: " + rawOtp + ". It is valid for 5 minutes.";
            emailService.sendEmail(user.getEmail().trim(), subject, body);
        }

        // If user not found → do nothing (to prevent user enumeration)
    }

 // Verify OTP and reset password
    @Transactional
    public boolean verifyOtpAndResetPassword(ResetPasswordRequestDto request) {
        // Find user by email
        Optional<User> optionalUser = userRepository.findByEmail(request.getEmail());
        if (optionalUser.isEmpty()) return false;

        User user = optionalUser.get();

        // Check if OTP and expiry exist
        if (user.getOtp() == null || user.getOtpExpiry() == null) return false;

        // Check if OTP expired
        if (LocalDateTime.now().isAfter(user.getOtpExpiry())) return false;

        // Verify OTP hash (compare entered OTP with stored hashed OTP)
        boolean otpMatches = passwordEncoder.matches(request.getOtp(), user.getOtp());
        if (!otpMatches) return false;

        // OTP valid → reset password
        String hashedPassword = passwordEncoder.encode(request.getNewPassword());
        user.setPasswordHash(hashedPassword);

        // Clear OTP and expiry
        user.setOtp(null);
        user.setOtpExpiry(null);

        // Save updated record
        userRepository.save(user);
        return true;
    }
    
    public boolean login(String email, String password) {
        User user = userRepository.findByEmail(email).orElse(null);

        if (user == null) {
            return false; // User not found
        }

        // Compare raw password with hashed password
        return passwordEncoder.matches(password, user.getPasswordHash());
    }



}
