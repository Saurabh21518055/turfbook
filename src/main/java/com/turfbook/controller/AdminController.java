//
//package com.turfbook.controller;
//
//import com.turfbook.dto.ForgetPasswordRequestDto;
//import com.turfbook.dto.LoginRequestDto;
//import com.turfbook.dto.ResetPasswordRequestDto;
//import com.turfbook.service.AdminService;
//import jakarta.validation.Valid;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/admin")
//public class AdminController {
//
//    @Autowired
//    private AdminService adminService;
//
//    // LOGIN using JSON
//    @PostMapping("/login")
//    public ResponseEntity<String> login(@RequestBody LoginRequestDto request) {
//        boolean success = adminService.login(request.getEmail(), request.getPassword());
//        return success ? ResponseEntity.ok("Admin login successful")
//                       : ResponseEntity.status(401).body("Invalid credentials");
//    }
//
//    @PostMapping("/forget-password")
//    public ResponseEntity<String> forgetPassword(@Valid @RequestBody ForgetPasswordRequestDto request) {
//        adminService.generateOtp(request.getEmail());
//        return ResponseEntity.ok("If account exists, an OTP has been sent.");
//    }
//
//    @PostMapping("/reset-password")
//    public ResponseEntity<String> resetPassword(@Valid @RequestBody ResetPasswordRequestDto request) {
//        if (adminService.resetPassword(request.getEmail(), request.getOtp(), request.getNewPassword())) {
//            return ResponseEntity.ok("Password reset successful");
//        }
//        return ResponseEntity.badRequest().body("Invalid or expired OTP");
//    }
//}
//

package com.turfbook.controller;

import com.turfbook.dto.ErrorResponseDto;
import com.turfbook.dto.ForgetPasswordRequestDto;
import com.turfbook.dto.LoginRequestDto;
import com.turfbook.dto.LoginResponseDto;
import com.turfbook.dto.OwnerResponseDto;
import com.turfbook.dto.ResetPasswordRequestDto;
import com.turfbook.model.OwnerTemp;
import com.turfbook.repository.OwnerTempRepository;
import com.turfbook.service.AdminService;

import jakarta.validation.Valid;

import com.turfbook.config.JwtUtil;  // Import JwtUtil to generate the JWT token

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;  // Admin service for verifying login credentials

    @Autowired
    private JwtUtil jwtUtil;  // JwtUtil for generating JWT tokens

 
    @Autowired
    OwnerTempRepository ownerTempRepository;
    
    @GetMapping("/owners")
    public ResponseEntity<List<OwnerResponseDto>> getOwnersList() {
        List<OwnerResponseDto> owners = ownerTempRepository.findAll().stream()
            .map(owner -> new OwnerResponseDto(
                owner.getId(),
                owner.getOwnerName(),
                owner.getContactNo(),
                owner.getEmail(),
//                owner.getTurfName(),  // optional, if needed in list
               null, null, null, null, null, null, null, null, null, null,
                owner.getIsApproved(),
                null, // no image in list,
                null
            ))
            .toList();
        return ResponseEntity.ok(owners);
    }

    @GetMapping("/owner/{id}")
    public ResponseEntity<OwnerResponseDto> getOwnerDetails(@PathVariable Long id) {
        OwnerTemp owner = ownerTempRepository.findById(id).orElse(null);
        if (owner == null) return ResponseEntity.notFound().build();

        String base64Image = null;
        if (owner.getImageData() != null) {
            base64Image = "data:" + owner.getImageContentType() + ";base64," +
                          java.util.Base64.getEncoder().encodeToString(owner.getImageData());
        }

        OwnerResponseDto dto = new OwnerResponseDto(
            owner.getId(),
            owner.getOwnerName(),
            owner.getContactNo(),
            owner.getEmail(),
            owner.getTurfName(),
            owner.getTurfSize(),
            owner.getLocationUrl(),
            owner.getState(),
            owner.getCity(),
            owner.getArea(),
            owner.getAddress(),
            owner.getPricePerHour(),
            owner.getDiscount(),
            owner.getTournamentSlotPrice(),
            owner.getIsApproved(),
            base64Image,
            owner.getAdvancePaymentPercentage()
        );

        return ResponseEntity.ok(dto);
    }


//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody LoginRequestDto req) {
//
//    	try {
//
//            System.out.println("Admin Login API Called: " + req.getEmail());
//
//            boolean valid = adminService.login(req.getEmail(), req.getPassword());
//
//            if (!valid) {
//                return ResponseEntity.status(401).body("Invalid credentials");
//            }
//
//            String token = jwtUtil.generateToken(req.getEmail(), "ADMIN");
//
//            return ResponseEntity.ok(
//                    new LoginResponseDto(req.getEmail(), "ADMIN", token)
//            );
//
//        } catch (Exception e) {
//            e.printStackTrace(); // IMPORTANT — shows real error
//            return ResponseEntity.status(500).body("Server error: " + e.getMessage());
//        }
//    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto req) {
    	System.out.println("Login request received for: " + req.getEmail());
        try {
            boolean valid = adminService.login(req.getEmail(), req.getPassword());

            if (!valid) {
                return ResponseEntity.status(401)
                        .body(new ErrorResponseDto("Invalid credentials"));
            }
System.out.println("tokennnnnnnnnnnnnnnnnnnnnn generated for admin ");
            String token = jwtUtil.generateToken(req.getEmail(), "ADMIN");
            return ResponseEntity.ok(new LoginResponseDto(req.getEmail(), "ADMIN", token));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500)
                    .body(new ErrorResponseDto("Server error: " + e.getMessage()));
        }
    }
    // Forgot Password endpoint (not directly related to login/logout)
    @PostMapping("/forget-password")
    public ResponseEntity<String> forgetPassword(@Valid @RequestBody ForgetPasswordRequestDto request) {
        adminService.generateOtp(request.getEmail());  // Generate OTP for password reset
        return ResponseEntity.ok("If account exists, an OTP has been sent.");
    }

    // Reset Password endpoint (not directly related to login/logout)
    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@Valid @RequestBody ResetPasswordRequestDto request) {
        boolean resetSuccessful = adminService.resetPassword(request.getEmail(), request.getOtp(), request.getNewPassword());

        if (resetSuccessful) {
            return ResponseEntity.ok("Password reset successful");
        }

        // If OTP is invalid or expired, return a Bad Request (400) response
        return ResponseEntity.badRequest().body("Invalid or expired OTP");
    }
    
    @PutMapping("/owner/approve/{id}")
    public ResponseEntity<String> approveOwner(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.approveOwner(id));
    }
 
    
}

