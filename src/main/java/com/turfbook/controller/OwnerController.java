package com.turfbook.controller;



import com.fasterxml.jackson.databind.ObjectMapper;
import com.turfbook.config.JwtUtil;
import com.turfbook.dto.ErrorResponseDto;
import com.turfbook.dto.LoginRequestDto;
import com.turfbook.dto.LoginResponseDto;
import com.turfbook.dto.OwnerRegistrationDto;
import com.turfbook.model.Owner;
import com.turfbook.model.Slot;
import com.turfbook.model.Turf;
import com.turfbook.repository.SlotRepository;
import com.turfbook.repository.TurfRepository;
import com.turfbook.service.OwnerService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/owners")
public class OwnerController {

    @Autowired
    private OwnerService ownerService;

    @Autowired
    private ObjectMapper objectMapper;
    
    @Autowired
    private TurfRepository turfRepository;
    
    @Autowired
    private SlotRepository slotRepository;


    @Autowired
    private JwtUtil jwtUtil;  // JwtUtil for generating JWT tokens

    @PostMapping(path = "/register", consumes = {"multipart/form-data"})
    public ResponseEntity<String> registerOwner(
            @RequestPart("data") String data,
            @RequestPart(value = "image", required = false) MultipartFile image) throws Exception {

        OwnerRegistrationDto dto = objectMapper.readValue(data, OwnerRegistrationDto.class);
        String result = ownerService.registerOwner(dto, image);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> getOwnerImage(@PathVariable Long id) {
        return ownerService.getTempOwnerImage(id);
    }

    @PostMapping("/login")
    public ResponseEntity<?> ownerLogin(@RequestBody LoginRequestDto req) {
    	System.out.println("Login request received for: " + req.getEmail());
    	try {
            // Validate owner login
            boolean valid = ownerService.login(req.getEmail(), req.getPassword());

            if (!valid) {
                return ResponseEntity.status(401).body(new ErrorResponseDto("Invalid credentials"));
            }

            // Generate JWT token if login is valid
            String token = jwtUtil.generateToken(req.getEmail(), "OWNER");
System.out.println("token generated  for owner iiiiii");
            // Return login response with token
            return ResponseEntity.ok(new LoginResponseDto(req.getEmail(), "OWNER", token));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(new ErrorResponseDto("Server error: " + e.getMessage()));
        }
    }
//    @GetMapping("/me")
//    public ResponseEntity<?> getOwnerDetails(@AuthenticationPrincipal Owner owner) {
//        if (owner == null) {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
//        }
//
//        // Fetch owner's turfs
//        List<Turf> turfs = turfRepository.findByOwner(owner);
//
//        // For each turf, fetch slots and images (optional, can use @OneToMany fetch type EAGER if needed)
//        turfs.forEach(turf -> {
//            turf.setImages(turf.getImages());  // Load images
//            List<Slot> slots = slotRepository.findByTurf(turf);
//            turf.setSlots(slots); // If you add slots list in Turf
//        });
//
//        Map<String, Object> response = new HashMap<>();
//        response.put("owner", owner);
//        response.put("turfs", turfs);
//
//        return ResponseEntity.ok(response);
//    }

}

