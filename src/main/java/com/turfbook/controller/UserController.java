//package com.turfbook.controller;
//
//
//import com.turfbook.config.JwtUtil;
//import com.turfbook.dto.ErrorResponseDto;
////Importing all required classes and annotations
//import com.turfbook.dto.ForgetPasswordRequestDto; // DTO for forget password request (email input)
//import com.turfbook.dto.LoginRequestDto;
//import com.turfbook.dto.LoginResponseDto;
//import com.turfbook.dto.RegisterUserDto; // DTO for user registration data
//import com.turfbook.dto.ResetPasswordRequestDto; // DTO for resetting password (email, OTP, new password)
//import com.turfbook.model.User; // Model class representing a user entity in the database
//import com.turfbook.service.UserService; // Service layer class that contains business logic for user operations
//
//import org.springframework.beans.factory.annotation.Autowired; // Used for dependency injection of beans
//import org.springframework.http.ResponseEntity; // Used to create and send HTTP responses
//import org.springframework.web.bind.annotation.*; // Imports REST controller annotations like @RestController, @PostMapping, etc.
//import jakarta.validation.Valid; // Ensures request body fields are validated based on DTO annotations
//
///**
//* REST Controller for handling user-related API endpoints.
//* It exposes routes for registration, password reset, etc.
//*/
////@CrossOrigin(origins = "http://localhost:5173")
//@RestController // Marks this class as a REST controller so that Spring can handle HTTP requests automatically
//@RequestMapping("/api/users") // Base URL path for all endpoints inside this controller (e.g., /api/users/register/user)
//public class UserController {
//
// @Autowired // Automatically injects the UserService instance into this controller
// private UserService userService; // Reference to the service layer that handles business logic
//@Autowired
//JwtUtil jwtUtil;
// /**
//  * Registers a new user in the system.
//  * Endpoint: POST /api/users/register/user
//  */
// @PostMapping("/register/user") // Maps HTTP POST requests to this method for the given URL
// public ResponseEntity<String> register(@Valid @RequestBody RegisterUserDto dto) { 
//     // @Valid ensures DTO is validated, @RequestBody maps incoming JSON to RegisterUserDto
//
//     User saved = userService.registerUser(dto); // Calls service layer to handle registration and return saved user
//
//     return ResponseEntity.status(201) // Builds an HTTP response with status 201 (Created)
//             .body("Registration successful for: " + saved.getEmail()); 
//             // Returns a message including the user's registered email
// }
//
// /**
//  * Sends an OTP email to the user for password reset.
//  * Endpoint: POST /api/users/forget-password
//  */
// @PostMapping("/forget-password") // Maps POST requests for forget password functionality
// public ResponseEntity<String> forgetPassword(@Valid @RequestBody ForgetPasswordRequestDto request) {
//     // @RequestBody maps JSON body to ForgetPasswordRequestDto (which contains email)
//     // @Valid ensures email is valid according to DTO validation rules
//
//     userService.generateOtpAndSendEmail(request.getEmail()); 
//     // Calls service to generate OTP and send it to the user's email
//
//     return ResponseEntity.ok("If the account exists, an OTP has been sent to your email."); 
//     // Always return same response for security (don’t reveal if email exists)
// }
//
// /**
//  * Resets user's password after verifying the OTP.
//  * Endpoint: POST /api/users/reset-password
//  */
// @PostMapping("/reset-password") // Maps POST requests for resetting password
// public ResponseEntity<String> resetPassword(@Valid @RequestBody ResetPasswordRequestDto request) {
//     // @Valid validates input (email, otp, newPassword) from JSON body mapped to ResetPasswordRequestDto
//
//     boolean success = userService.verifyOtpAndResetPassword(request); 
//     // Calls service to check OTP validity and reset the password if correct
//
//     if (success) { 
//         // If OTP verification succeeds
//         return ResponseEntity.ok("Password has been reset successfully."); 
//         // Return success response with HTTP 200
//     } else {
//         // If OTP is invalid or expired
//         return ResponseEntity.badRequest().body("Invalid or expired OTP."); 
//         // Return 400 Bad Request response
//     }
// }
//
//// @PostMapping("/login")
//// public ResponseEntity<?> userLogin(@RequestBody LoginRequestDto req) {
////     try {
////         boolean valid = userService.login(req.getEmail(), req.getPassword());
////
////         System.out.println(req.getEmail());
////         if (!valid) {
////             return ResponseEntity.status(401).body(new ErrorResponseDto("Invalid credentials"));
////         }
////
////         String token = jwtUtil.generateToken(req.getEmail(), "USER");
////         System.out.println("token received");
////         return ResponseEntity.ok(new LoginResponseDto(req.getEmail(), "USER", token));
////     } catch (Exception e) {
////         e.printStackTrace();
////         return ResponseEntity.status(500).body(new ErrorResponseDto("Server error: " + e.getMessage()));
////     }
//// }
// @PostMapping("/login")
// public ResponseEntity<?> userLogin(@RequestBody LoginRequestDto req) {
//     System.out.println("Login request received for: " + req.getEmail());
//     try {
//         boolean valid = userService.login(req.getEmail(), req.getPassword());
//
//         if (!valid) {
//             return ResponseEntity.status(401).body(new ErrorResponseDto("Invalid credentials"));
//         }
//
//         String token = jwtUtil.generateToken(req.getEmail(), "USER");
//         System.out.println("token generated player");
//         return ResponseEntity.ok(new LoginResponseDto(req.getEmail(), "USER", token));
//     } catch (Exception e) {
//         e.printStackTrace();
//         return ResponseEntity.status(500).body(new ErrorResponseDto("Server error: " + e.getMessage()));
//     }
// }
//
// 
//// @PostMapping("/logout")
//// public ResponseEntity<String> logout(
////         @RequestHeader(value = "Authorization", required = false) String authHeader) {
////
////     System.out.println("logout");
////
////     if (authHeader == null || !authHeader.startsWith("Bearer ")) {
////         return ResponseEntity.badRequest().body("No token provided");
////     }
////
////     System.out.println("logout");
////     // Stateless JWT → logout is only frontend token removal
////     return ResponseEntity.ok("Logged out successfully");
//// }
//
//
//}
//
package com.turfbook.controller; // Controller package

import com.turfbook.config.JwtUtil; // Utility for JWT token handling
import com.turfbook.dto.ErrorResponseDto; // DTO for error messages
import com.turfbook.dto.ForgetPasswordRequestDto; // DTO for forget-password request
import com.turfbook.dto.LoginRequestDto; // DTO for login input
import com.turfbook.dto.LoginResponseDto; // DTO for login response
import com.turfbook.dto.RegisterUserDto; // DTO for user registration
import com.turfbook.dto.ResetPasswordRequestDto; // DTO for reset password request
import com.turfbook.model.User; // User model/entity
import com.turfbook.service.UserService; // Service handling business logic

import org.springframework.beans.factory.annotation.Autowired; // For dependency injection
import org.springframework.http.ResponseEntity; // Standard HTTP response object
import org.springframework.web.bind.annotation.*; // REST controller annotations
import jakarta.validation.Valid; // For validating incoming DTOs

/**
* REST Controller for handling user-related API endpoints.
* It exposes routes for registration, password reset, etc.
*/
//@CrossOrigin(origins = "http://localhost:5173")
@RestController // Marks this class as REST controller
@RequestMapping("/api/users") // Base API path for all user endpoints
public class UserController {

 @Autowired // Injects UserService instance
 private UserService userService; // Service layer for user operations

 @Autowired // Injects JwtUtil instance
 JwtUtil jwtUtil; // Utility class for generating JWT tokens

 /**
  * Registers a new user.
  */
 @PostMapping("/register/user") // Handles POST request to register user
 public ResponseEntity<String> register(@Valid @RequestBody RegisterUserDto dto) { // Validates and maps JSON to DTO
     User saved = userService.registerUser(dto); // Call service to register user
     return ResponseEntity.status(201) // Return HTTP 201 (Created)
             .body("Registration successful for: " + saved.getEmail()); // Response message
 }

 /**
  * Sends OTP for password reset.
  */
 @PostMapping("/forget-password") // Endpoint for sending OTP email
 public ResponseEntity<String> forgetPassword(@Valid @RequestBody ForgetPasswordRequestDto request) { // Valid request body
     userService.generateOtpAndSendEmail(request.getEmail()); // Generate OTP + send email
     return ResponseEntity.ok("If the account exists, an OTP has been sent to your email."); // Secure response
 }

 /**
  * Resets the user's password after OTP verification.
  */
 @PostMapping("/reset-password") // Endpoint to reset password
 public ResponseEntity<String> resetPassword(@Valid @RequestBody ResetPasswordRequestDto request) { // Validates input
     boolean success = userService.verifyOtpAndResetPassword(request); // Check OTP and reset password

     if (success) { // If OTP is valid
         return ResponseEntity.ok("Password has been reset successfully."); // Success response
     } else { // If OTP invalid or expired
         return ResponseEntity.badRequest().body("Invalid or expired OTP."); // Error response
     }
 }

 @PostMapping("/login") // Login endpoint
 public ResponseEntity<?> userLogin(@RequestBody LoginRequestDto req) { // Maps login JSON to DTO
     System.out.println("Login request received for: " + req.getEmail()); // Debug log

     try {
         boolean valid = userService.login(req.getEmail(), req.getPassword()); // Validate login

         if (!valid) { // If invalid credentials
             return ResponseEntity.status(401).body(new ErrorResponseDto("Invalid credentials")); // Return 401
         }

         String token = jwtUtil.generateToken(req.getEmail(), "USER"); // Generate JWT token
         System.out.println("token generated player"); // Debug log

         return ResponseEntity.ok(new LoginResponseDto(req.getEmail(), "USER", token)); // Return login response

     } catch (Exception e) { // Handle unexpected errors
         e.printStackTrace(); // Log error
         return ResponseEntity.status(500).body(new ErrorResponseDto("Server error: " + e.getMessage())); // Return 500
     }
 }

 // Logout logic (commented out)
 // Stateless JWT → logout only requires deleting token on frontend

}
