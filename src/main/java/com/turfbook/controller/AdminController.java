////
////package com.turfbook.controller;
////
////import com.turfbook.dto.ForgetPasswordRequestDto;
////import com.turfbook.dto.LoginRequestDto;
////import com.turfbook.dto.ResetPasswordRequestDto;
////import com.turfbook.service.AdminService;
////import jakarta.validation.Valid;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.http.ResponseEntity;
////import org.springframework.web.bind.annotation.*;
////
////@RestController
////@RequestMapping("/api/admin")
////public class AdminController {
////
////    @Autowired
////    private AdminService adminService;
////
////    // LOGIN using JSON
////    @PostMapping("/login")
////    public ResponseEntity<String> login(@RequestBody LoginRequestDto request) {
////        boolean success = adminService.login(request.getEmail(), request.getPassword());
////        return success ? ResponseEntity.ok("Admin login successful")
////                       : ResponseEntity.status(401).body("Invalid credentials");
////    }
////
////    @PostMapping("/forget-password")
////    public ResponseEntity<String> forgetPassword(@Valid @RequestBody ForgetPasswordRequestDto request) {
////        adminService.generateOtp(request.getEmail());
////        return ResponseEntity.ok("If account exists, an OTP has been sent.");
////    }
////
////    @PostMapping("/reset-password")
////    public ResponseEntity<String> resetPassword(@Valid @RequestBody ResetPasswordRequestDto request) {
////        if (adminService.resetPassword(request.getEmail(), request.getOtp(), request.getNewPassword())) {
////            return ResponseEntity.ok("Password reset successful");
////        }
////        return ResponseEntity.badRequest().body("Invalid or expired OTP");
////    }
////}
////
//
//package com.turfbook.controller;
//
//import com.turfbook.dto.ErrorResponseDto;
//import com.turfbook.dto.ForgetPasswordRequestDto;
//import com.turfbook.dto.LoginRequestDto;
//import com.turfbook.dto.LoginResponseDto;
//import com.turfbook.dto.OwnerResponseDto;
//import com.turfbook.dto.ResetPasswordRequestDto;
//import com.turfbook.model.OwnerTemp;
//import com.turfbook.repository.OwnerTempRepository;
//import com.turfbook.service.AdminService;
//
//import jakarta.validation.Valid;
//
//import com.turfbook.config.JwtUtil;  // Import JwtUtil to generate the JWT token
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/admin")
//public class AdminController {
//
//    @Autowired
//    private AdminService adminService;  // Admin service for verifying login credentials
//
//    @Autowired
//    private JwtUtil jwtUtil;  // JwtUtil for generating JWT tokens
//
// 
//    @Autowired
//    OwnerTempRepository ownerTempRepository;
//    
//    @GetMapping("/owners")
//    public ResponseEntity<List<OwnerResponseDto>> getOwnersList() {
//        List<OwnerResponseDto> owners = ownerTempRepository.findAll().stream()
//            .map(owner -> new OwnerResponseDto(
//                owner.getId(),
//                owner.getOwnerName(),
//                owner.getContactNo(),
//                owner.getEmail(),
////                owner.getTurfName(),  // optional, if needed in list
//               null, null, null, null, null, null, null, null, null, null,
//                owner.getIsApproved(),
//                null, // no image in list,
//                null
//            ))
//            .toList();
//        return ResponseEntity.ok(owners);
//    }
//
//    @GetMapping("/owner/{id}")
//    public ResponseEntity<OwnerResponseDto> getOwnerDetails(@PathVariable Long id) {
//        OwnerTemp owner = ownerTempRepository.findById(id).orElse(null);
//        if (owner == null) return ResponseEntity.notFound().build();
//
//        String base64Image = null;
//        if (owner.getImageData() != null) {
//            base64Image = "data:" + owner.getImageContentType() + ";base64," +
//                          java.util.Base64.getEncoder().encodeToString(owner.getImageData());
//        }
//
//        OwnerResponseDto dto = new OwnerResponseDto(
//            owner.getId(),
//            owner.getOwnerName(),
//            owner.getContactNo(),
//            owner.getEmail(),
//            owner.getTurfName(),
//            owner.getTurfSize(),
//            owner.getLocationUrl(),
//            owner.getState(),
//            owner.getCity(),
//            owner.getArea(),
//            owner.getAddress(),
//            owner.getPricePerHour(),
//            owner.getDiscount(),
//            owner.getTournamentSlotPrice(),
//            owner.getIsApproved(),
//            base64Image,
//            owner.getAdvancePaymentPercentage()
//        );
//
//        return ResponseEntity.ok(dto);
//    }
//
//
////    @PostMapping("/login")
////    public ResponseEntity<?> login(@RequestBody LoginRequestDto req) {
////
////    	try {
////
////            System.out.println("Admin Login API Called: " + req.getEmail());
////
////            boolean valid = adminService.login(req.getEmail(), req.getPassword());
////
////            if (!valid) {
////                return ResponseEntity.status(401).body("Invalid credentials");
////            }
////
////            String token = jwtUtil.generateToken(req.getEmail(), "ADMIN");
////
////            return ResponseEntity.ok(
////                    new LoginResponseDto(req.getEmail(), "ADMIN", token)
////            );
////
////        } catch (Exception e) {
////            e.printStackTrace(); // IMPORTANT — shows real error
////            return ResponseEntity.status(500).body("Server error: " + e.getMessage());
////        }
////    }
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody LoginRequestDto req) {
//    	System.out.println("Login request received for: " + req.getEmail());
//        try {
//            boolean valid = adminService.login(req.getEmail(), req.getPassword());
//
//            if (!valid) {
//                return ResponseEntity.status(401)
//                        .body(new ErrorResponseDto("Invalid credentials"));
//            }
//System.out.println("tokennnnnnnnnnnnnnnnnnnnnn generated for admin ");
//            String token = jwtUtil.generateToken(req.getEmail(), "ADMIN");
//            return ResponseEntity.ok(new LoginResponseDto(req.getEmail(), "ADMIN", token));
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(500)
//                    .body(new ErrorResponseDto("Server error: " + e.getMessage()));
//        }
//    }
//    // Forgot Password endpoint (not directly related to login/logout)
//    @PostMapping("/forget-password")
//    public ResponseEntity<String> forgetPassword(@Valid @RequestBody ForgetPasswordRequestDto request) {
//        adminService.generateOtp(request.getEmail());  // Generate OTP for password reset
//        return ResponseEntity.ok("If account exists, an OTP has been sent.");
//    }
//
//    // Reset Password endpoint (not directly related to login/logout)
//    @PostMapping("/reset-password")
//    public ResponseEntity<String> resetPassword(@Valid @RequestBody ResetPasswordRequestDto request) {
//        boolean resetSuccessful = adminService.resetPassword(request.getEmail(), request.getOtp(), request.getNewPassword());
//
//        if (resetSuccessful) {
//            return ResponseEntity.ok("Password reset successful");
//        }
//
//        // If OTP is invalid or expired, return a Bad Request (400) response
//        return ResponseEntity.badRequest().body("Invalid or expired OTP");
//    }
//    
//    @PutMapping("/owner/approve/{id}")
//    public ResponseEntity<String> approveOwner(@PathVariable Long id) {
//        return ResponseEntity.ok(adminService.approveOwner(id));
//    }
// 
//    
//}
//
package com.turfbook.controller; // Package declaration for admin-related controllers

import com.turfbook.dto.ErrorResponseDto; // DTO for sending error responses
import com.turfbook.dto.ForgetPasswordRequestDto; // DTO for forget password requests
import com.turfbook.dto.LoginRequestDto; // DTO for login requests
import com.turfbook.dto.LoginResponseDto; // DTO for login responses
import com.turfbook.dto.OwnerResponseDto; // DTO for returning owner details
import com.turfbook.dto.ResetPasswordRequestDto; // DTO for password reset requests
import com.turfbook.model.OwnerTemp; // Model representing temporarily registered owners
import com.turfbook.repository.OwnerTempRepository; // Repository for OwnerTemp table
import com.turfbook.service.AdminService; // Service for admin-related business logic

import jakarta.validation.Valid; // Ensures validation annotations in DTOs are enforced

import com.turfbook.config.JwtUtil;  // Utility class to generate JWT tokens

import java.util.List; // To handle lists of owners

import org.springframework.beans.factory.annotation.Autowired; // For dependency injection
import org.springframework.http.ResponseEntity; // To build HTTP responses
import org.springframework.web.bind.annotation.*; // Spring annotations for REST controllers

@RestController // Marks this class as a REST controller
@RequestMapping("/api/admin") // Base URL path for all admin endpoints
public class AdminController {

    @Autowired
    private AdminService adminService;  // Injects AdminService for admin operations

    @Autowired
    private JwtUtil jwtUtil;  // Injects JwtUtil for generating JWT tokens

    @Autowired
    OwnerTempRepository ownerTempRepository; // Repository to access OwnerTemp entities

    @GetMapping("/owners") // Endpoint to get a list of all registered owners at admin dashboard
    public ResponseEntity<List<OwnerResponseDto>> getOwnersList() {
        List<OwnerResponseDto> owners = ownerTempRepository.findAll().stream() // Fetch all temp owners
            .map(owner -> new OwnerResponseDto(
                owner.getId(), // Owner ID
                owner.getOwnerName(), // Owner name
                owner.getContactNo(), // Contact number
                owner.getEmail(), // Email
//                owner.getTurfName(),  // optional, if needed in list
               null, null, null, null, null, null, null, null, null, null, // other fields not included in list
                owner.getIsApproved(), // Approval status
                null, // Image not included in list
                null // Advance payment percentage not included
            ))
            .toList(); // Collect as a list
        return ResponseEntity.ok(owners); // Return list with HTTP 200
    }

    @GetMapping("/owner/{id}") // Endpoint to get details of a single owner by ID at admin side to see details
    public ResponseEntity<OwnerResponseDto> getOwnerDetails(@PathVariable Long id) {
        OwnerTemp owner = ownerTempRepository.findById(id).orElse(null); // Fetch owner by ID
        if (owner == null) return ResponseEntity.notFound().build(); // Return 404 if not found

        String base64Image = null; // Initialize base64 image string
        if (owner.getImageData() != null) { // If owner has uploaded an image
            base64Image = "data:" + owner.getImageContentType() + ";base64," + // Build base64 image string
                          java.util.Base64.getEncoder().encodeToString(owner.getImageData());
        }

        OwnerResponseDto dto = new OwnerResponseDto( // Map owner entity to DTO
            owner.getId(), // Owner ID
            owner.getOwnerName(), // Name
            owner.getContactNo(), // Contact number
            owner.getEmail(), // Email
            owner.getTurfName(), // Turf name
            owner.getTurfSize(), // Turf size
            owner.getLocationUrl(), // Location URL
            owner.getState(), // State
            owner.getCity(), // City
            owner.getArea(), // Area
            owner.getAddress(), // Address
            owner.getPricePerHour(), // Price per hour
            owner.getDiscount(), // Discount
            owner.getTournamentSlotPrice(), // Tournament slot price
            owner.getIsApproved(), // Approval status
            base64Image, // Base64 encoded image
            owner.getAdvancePaymentPercentage() // Advance payment percentage
        );

        return ResponseEntity.ok(dto); // Return owner details with HTTP 200
    }

    @PostMapping("/login") // Endpoint for admin login
    public ResponseEntity<?> login(@RequestBody LoginRequestDto req) {
    	System.out.println("Login request received for: " + req.getEmail()); // Log login attempt
        try {
            boolean valid = adminService.login(req.getEmail(), req.getPassword()); // Validate credentials

            if (!valid) { // If login fails
                return ResponseEntity.status(401) // Return 401 Unauthorized
                        .body(new ErrorResponseDto("Invalid credentials")); // Return error message
            }
System.out.println("tokennnnnnnnnnnnnnnnnnnnnn generated for admin "); // Debug log
            String token = jwtUtil.generateToken(req.getEmail(), "ADMIN"); // Generate JWT token
            return ResponseEntity.ok(new LoginResponseDto(req.getEmail(), "ADMIN", token)); // Return login response

        } catch (Exception e) { // Catch any server errors
            e.printStackTrace(); // Print stack trace for debugging
            return ResponseEntity.status(500) // Return HTTP 500
                    .body(new ErrorResponseDto("Server error: " + e.getMessage())); // Return error message
        }
    }

    @PostMapping("/forget-password") // Endpoint for admin forgot password
    public ResponseEntity<String> forgetPassword(@Valid @RequestBody ForgetPasswordRequestDto request) {
        adminService.generateOtp(request.getEmail());  // Generate OTP and send email
        return ResponseEntity.ok("If account exists, an OTP has been sent."); // Return generic response
    }

    @PostMapping("/reset-password") // Endpoint for admin password reset
    public ResponseEntity<String> resetPassword(@Valid @RequestBody ResetPasswordRequestDto request) {
        boolean resetSuccessful = adminService.resetPassword(request.getEmail(), request.getOtp(), request.getNewPassword()); // Reset password if OTP valid

        if (resetSuccessful) { // If reset succeeds
            return ResponseEntity.ok("Password reset successful"); // Return success message
        }

        return ResponseEntity.badRequest().body("Invalid or expired OTP"); // Return error if OTP invalid/expired
    }
    
    @PutMapping("/owner/approve/{id}") // Endpoint to approve a pending owner //a admin approve the  owner
    public ResponseEntity<String> approveOwner(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.approveOwner(id)); // Call service to approve and return response
    }
 
}

