//
//package com.turfbook.controller; // Controller package
//
//import com.fasterxml.jackson.databind.ObjectMapper; // Used to convert JSON to Java objects
//import com.turfbook.config.JwtUtil; // Utility for generating JWT tokens
//import com.turfbook.dto.ErrorResponseDto; // DTO for error message response
//import com.turfbook.dto.LoginRequestDto; // DTO for login request
//import com.turfbook.dto.LoginResponseDto; // DTO for login response with token
//import com.turfbook.dto.OwnerRegistrationDto; // DTO for owner registration input
//import com.turfbook.dto.SlotDTO;
//import com.turfbook.model.Owner; // Owner entity
//import com.turfbook.model.Slot; // Slot entity
//import com.turfbook.model.Turf; // Turf entity
//import com.turfbook.model.TurfImage;
//import com.turfbook.repository.OwnerRepository;
//import com.turfbook.repository.SlotRepository; // Repository for slot
//import com.turfbook.repository.TurfImageRepository;
//import com.turfbook.repository.TurfRepository; // Repository for turf
//import com.turfbook.service.OwnerService; // Service layer for owner operations
//
//import jakarta.servlet.http.HttpServletRequest;
//
//import java.time.LocalDate;
//import java.util.HashMap; // HashMap for dynamic responses
//import java.util.List; // List collection
//import java.util.Map; // Map collection
//
//import org.springframework.beans.factory.annotation.Autowired; // Auto wiring dependencies
//import org.springframework.format.annotation.DateTimeFormat;
//import org.springframework.http.HttpStatus; // HTTP status codes
//import org.springframework.http.ResponseEntity; // Standard REST response wrapper
//import org.springframework.security.core.annotation.AuthenticationPrincipal; // Get logged-in user details
//import org.springframework.web.bind.annotation.*; // REST controller annotations
//import org.springframework.web.multipart.MultipartFile; // For file uploads
//
//@RestController // Marks this as a REST controller
//@RequestMapping("/api/owners") // Base URL for owner APIs
//public class OwnerController {
//
//    @Autowired
//    private OwnerService ownerService; // Injecting OwnerService
//
//    @Autowired
//    private ObjectMapper objectMapper; // Used to parse JSON strings
//
//    @Autowired
//    private TurfRepository turfRepository; // Injecting turf repository
//
//    @Autowired
//    private SlotRepository slotRepository; // Injecting slot repository
//
//    @Autowired
//    private JwtUtil jwtUtil;  // Utility class for generating JWT tokens
//
//    @Autowired 
//    TurfImageRepository turfimageRepository;
//    
//
//    
//    @Autowired 
//    OwnerRepository ownerRepository;
//    @PostMapping(path = "/register", consumes = {"multipart/form-data"}) // API for register with image upload
//    public ResponseEntity<String> registerOwner(
//            @RequestPart("data") String data, // JSON data part
//            @RequestPart(value = "image", required = false) MultipartFile image) throws Exception { // Image upload part (optional)
//
//        OwnerRegistrationDto dto = objectMapper.readValue(data, OwnerRegistrationDto.class); // Convert JSON string to DTO
//        String result = ownerService.registerOwner(dto, image); // Call service method for registration
//        return ResponseEntity.ok(result); // Return success message
//    }
//
//    @GetMapping("/{id}/image") // API to get owner's image by ID
//    public ResponseEntity<byte[]> getOwnerImage(@PathVariable Long id) { // id from URL
//        return ownerService.getTempOwnerImage(id); // Return image as byte array
//    }
//
//    @PostMapping("/login") // Login API
//    public ResponseEntity<?> ownerLogin(@RequestBody LoginRequestDto req) { // Login data in request body
//        System.out.println("Login request received for: " + req.getEmail()); // Debug log
//        try {
//            boolean valid = ownerService.login(req.getEmail(), req.getPassword()); // Validate login
//
//            if (!valid) { // If invalid credentials
//                return ResponseEntity.status(401).body(new ErrorResponseDto("Invalid credentials")); // Return 401
//            }
//
//            String token = jwtUtil.generateToken(req.getEmail(), "OWNER"); // Generate JWT token
//            System.out.println("token generated for owner iiiiii"); // Debug log
//
//            return ResponseEntity.ok(new LoginResponseDto(req.getEmail(), "OWNER", token)); // Return login response with token
//
//        } catch (Exception e) { // Handle unexpected errors
//            e.printStackTrace(); // Print error
//            return ResponseEntity.status(500).body(new ErrorResponseDto("Server error: " + e.getMessage())); // Return 500
//        }
//    }
////    @GetMapping("/me")
////    public ResponseEntity<?> getOwnerDetails(HttpServletRequest request) {
////        System.out.println("ok");
////    	String authHeader = request.getHeader("Authorization");
////        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
////            return ResponseEntity.status(401).body(Map.of("error", "Unauthorized - Token missing"));
////        }
////
////        String token = authHeader.substring(7); // Remove "Bearer "
////        String email = jwtUtil.extractUsername(token); // Extract email from JWT
////
////        Owner owner = ownerRepository.findByEmail(email)
////            .orElse(null);
////
////        if (owner == null) {
////            return ResponseEntity.status(404).body(Map.of("error", "Owner not found"));
////        }
////
////        List<Turf> turfs = turfRepository.findByOwner(owner);
////        turfs.forEach(turf -> {
////            turf.setSlots(slotRepository.findByTurf(turf));
////            turf.setImages(turfimageRepository.findByTurf(turf));
////        });
////
////        return ResponseEntity.ok(Map.of(
////                "owner", owner,
////                "turfs", turfs,
////                "stats", Map.of("revenue", 0, "bookings", 0) // OPTIONAL
////        ));
////    }
////
//    @GetMapping("/me")
//    public ResponseEntity<?> getOwnerDetails(HttpServletRequest request) {
//        String authHeader = request.getHeader("Authorization");
//        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//            return ResponseEntity.status(401).body(Map.of("error", "Unauthorized - Token missing"));
//        }
//
//        String token = authHeader.substring(7);  // remove Bearer
//        String email = jwtUtil.extractUsername(token);
//
//        Owner owner = ownerRepository.findByEmail(email).orElse(null);
//        if (owner == null) {
//            return ResponseEntity.status(404).body(Map.of("error", "Owner not found"));
//        }
//
//        List<Turf> turfs = turfRepository.findByOwner(owner);
//        turfs.forEach(turf -> {
//            turf.setSlots(slotRepository.findByTurf(turf));
//            turf.setImages(turfimageRepository.findByTurf(turf));
//        });
//
//        return ResponseEntity.ok(Map.of(
//                "owner", owner,
//                "turfs", turfs
//        ));
//    
////}
//
//    // 🔹 GET OWNER DASHBOARD (OWNER + TURFS + SLOTS + IMAGES)
// // 🔹 GET SLOTS FOR SPECIFIC TURF & DATE (OWNER SIDE VIEW)
// // 🔹 GET SLOTS FOR SPECIFIC TURF & DATE
//    
//
//
//    }
//}

package com.turfbook.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.turfbook.config.JwtUtil;
import com.turfbook.dto.ErrorResponseDto;
import com.turfbook.dto.LoginRequestDto;
import com.turfbook.dto.LoginResponseDto;
import com.turfbook.dto.OwnerRegistrationDto;
import com.turfbook.dto.TurfDTO;
import com.turfbook.dto.TurfImageDTO;
import com.turfbook.model.Owner;
import com.turfbook.model.Turf;
import com.turfbook.model.TurfImage;
import com.turfbook.repository.OwnerRepository;
import com.turfbook.repository.SlotRepository;
import com.turfbook.repository.TurfImageRepository;
import com.turfbook.repository.TurfRepository;
import com.turfbook.service.OwnerService;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
    private TurfImageRepository turfImageRepository;

    @Autowired
    private OwnerRepository ownerRepository;

    @Autowired
    private JwtUtil jwtUtil;

    // Owner registration
    @PostMapping(path = "/register", consumes = {"multipart/form-data"})
    public ResponseEntity<String> registerOwner(
            @RequestPart("data") String data,
            @RequestPart(value = "image", required = false) MultipartFile image) throws Exception {

        OwnerRegistrationDto dto = objectMapper.readValue(data, OwnerRegistrationDto.class);
        String result = ownerService.registerOwner(dto, image);
        return ResponseEntity.ok(result);
    }

    // Get owner image by ID
//    @GetMapping("/{id}/image")
//    public ResponseEntity<byte[]> getOwnerImage(@PathVariable Long id) {
//        return ownerService.getTempOwnerImage(id);
//    }

    // Owner login
    @PostMapping("/login")
    public ResponseEntity<?> ownerLogin(@RequestBody LoginRequestDto req) {
        try {
            boolean valid = ownerService.login(req.getEmail(), req.getPassword());

            if (!valid) {
                return ResponseEntity.status(401).body(new ErrorResponseDto("Invalid credentials"));
            }

            String token = jwtUtil.generateToken(req.getEmail(), "OWNER");
            return ResponseEntity.ok(new LoginResponseDto(req.getEmail(), "OWNER", token));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(new ErrorResponseDto("Server error: " + e.getMessage()));
        }
    }

//    // Get owner dashboard (owner details + turfs + slots + images)
//    @GetMapping("/me")
//    public ResponseEntity<?> getOwnerDetails(HttpServletRequest request) {
//        String authHeader = request.getHeader("Authorization");
//        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//            return ResponseEntity.status(401).body(Map.of("error", "Unauthorized - Token missing"));
//        }
//
//        String token = authHeader.substring(7);
//        String email = jwtUtil.extractUsername(token);
//
//        Owner owner = ownerRepository.findByEmail(email).orElse(null);
//        if (owner == null) {
//            return ResponseEntity.status(404).body(Map.of("error", "Owner not found"));
//        }
//
//        List<Turf> turfs = turfRepository.findByOwner(owner);
//        turfs.forEach(turf -> {
//            turf.setSlots(slotRepository.findByTurf(turf));
//            turf.setImages(turfImageRepository.findByTurf(turf));
//        });
//
//        return ResponseEntity.ok(Map.of(
//                "owner", owner,
//                "turfs", turfs
//        ));
//    }

    @GetMapping("/me")
    public ResponseEntity<?> getOwnerDetails(HttpServletRequest request) {
        // 1. Extract Authorization header
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(401)
                    .body(Map.of("error", "Unauthorized - Token missing"));
        }

        // 2. Extract email from JWT
        String token = authHeader.substring(7);
        String email = jwtUtil.extractUsername(token);

        // 3. Find Owner
        Owner owner = ownerRepository.findByEmail(email).orElse(null);
        if (owner == null) {
            return ResponseEntity.status(404)
                    .body(Map.of("error", "Owner not found"));
        }

        // 4. Fetch Owner's Turfs
        List<Turf> turfs = turfRepository.findByOwner(owner);

        // 5. Convert Turf entities to TurfDTOs
        List<TurfDTO> turfDTOs = turfs.stream().map(turf -> {
            TurfDTO dto = new TurfDTO();
            dto.setTurfId(turf.getTurfId());
            dto.setTurfName(turf.getTurfName());
            dto.setPricePerHour(turf.getPricePerHour());
            dto.setTournamentSlotPrice(turf.getTournamentSlotPrice());
            dto.setRating(turf.getRating());

            // Convert TurfImage entities to Base64 URLs
            List<String> imageUrls = turf.getImages() != null ? 
                turf.getImages().stream()
                    .map(img -> "data:" + img.getImageContentType() + ";base64," +
                                Base64.getEncoder().encodeToString(img.getImageData()))
                    .collect(Collectors.toList())
                : List.of();
            dto.setImageUrls(imageUrls);

            return dto;
        }).collect(Collectors.toList());

        // 6. Return Owner + TurfDTOs
        return ResponseEntity.ok(Map.of(
                "owner", owner,
                "turfs", turfDTOs
        ));
    }  
 @PostMapping(value = "/turfs/{turfId}/images", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadTurfImages(
            @PathVariable Long turfId,
            @RequestParam("images[]") MultipartFile[] images) {

        Turf turf = turfRepository.findById(turfId).orElse(null);
        if (turf == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Turf not found"));
        }

        if (images.length > 6) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Maximum 6 images allowed"));
        }

        try {
            for (MultipartFile file : images) {
                if (!file.isEmpty()) {
                    TurfImage img = new TurfImage();
                    img.setTurf(turf);
                    img.setImageData(file.getBytes());
                    img.setImageFileName(file.getOriginalFilename());
                    img.setImageContentType(file.getContentType());
                    turfImageRepository.save(img);
                }
            }

            List<String> urls = turfImageRepository.findByTurf(turf).stream()
                    .map(img -> "data:" + img.getImageContentType() +
                            ";base64," + Base64.getEncoder()
                            .encodeToString(img.getImageData()))
                    .collect(Collectors.toList());

            return ResponseEntity.ok(Map.of("images", urls));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Could not upload images"));
        }
    }

    @DeleteMapping("/turfs/{turfId}/images")
    public ResponseEntity<?> deleteTurfImage(
            @PathVariable Long turfId,
            @RequestBody Map<String, String> body) {

        String imageUrl = body.get("imageUrl");
        if (imageUrl == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Missing imageUrl"));
        }

        Turf turf = turfRepository.findById(turfId).orElse(null);
        if (turf == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Turf not found"));
        }

        List<TurfImage> images = turfImageRepository.findByTurf(turf);
        TurfImage toRemove = null;
        for (TurfImage img : images) {
            String base64 = "data:" + img.getImageContentType() +
                    ";base64," + Base64.getEncoder()
                    .encodeToString(img.getImageData());
            if (base64.equals(imageUrl)) {
                toRemove = img;
                break;
            }
        }

        if (toRemove != null) {
            turfImageRepository.delete(toRemove);
        }

        List<String> updatedUrls = turfImageRepository.findByTurf(turf).stream()
                .map(img -> "data:" + img.getImageContentType() +
                        ";base64," + Base64.getEncoder()
                        .encodeToString(img.getImageData()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(Map.of("images", updatedUrls));
    }

    // <-- NEW METHOD ADDED TO FETCH TURF IMAGES FOR DASHBOARD -->
    @GetMapping("/turfs/{turfId}/images")
    public ResponseEntity<?> getTurfImages(@PathVariable Long turfId) {
        Turf turf = turfRepository.findById(turfId).orElse(null);
        if (turf == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Turf not found"));
        }

        List<String> urls = turfImageRepository.findByTurf(turf).stream()
                .map(img -> "data:" + img.getImageContentType() +
                        ";base64," + Base64.getEncoder()
                        .encodeToString(img.getImageData()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(Map.of("images", urls));
    }

}

//----------------------
//package com.turfbook.controller;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.turfbook.config.JwtUtil;
//import com.turfbook.dto.ErrorResponseDto;
//import com.turfbook.dto.LoginRequestDto;
//import com.turfbook.dto.LoginResponseDto;
//import com.turfbook.dto.OwnerRegistrationDto;
//import com.turfbook.dto.TurfDTO;
//import com.turfbook.model.Owner;
//import com.turfbook.model.Turf;
//import com.turfbook.model.TurfImage;
//import com.turfbook.repository.OwnerRepository;
//import com.turfbook.repository.SlotRepository;
//import com.turfbook.repository.TurfImageRepository;
//import com.turfbook.repository.TurfRepository;
//import com.turfbook.service.OwnerService;
//
//import jakarta.servlet.http.HttpServletRequest;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.util.Base64;
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//@RestController
//@RequestMapping("/api/owners")
//public class OwnerController {
//
//    @Autowired
//    private OwnerService ownerService;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @Autowired
//    private TurfRepository turfRepository;
//
//    @Autowired
//    private SlotRepository slotRepository;
//
//    @Autowired
//    private TurfImageRepository turfImageRepository;
//
//    @Autowired
//    private OwnerRepository ownerRepository;
//
//    @Autowired
//    private JwtUtil jwtUtil;
//
//    // Owner registration
//    @PostMapping(path = "/register", consumes = {"multipart/form-data"})
//    public ResponseEntity<String> registerOwner(
//            @RequestPart("data") String data,
//            @RequestPart(value = "image", required = false) MultipartFile image) throws Exception {
//
//        OwnerRegistrationDto dto = objectMapper.readValue(data, OwnerRegistrationDto.class);
//        String result = ownerService.registerOwner(dto, image);
//        return ResponseEntity.ok(result);
//    }
//
//    // Get owner image by ID
//    @GetMapping("/{id}/image")
//    public ResponseEntity<byte[]> getOwnerImage(@PathVariable Long id) {
//        return ownerService.getTempOwnerImage(id);
//    }
//
//    // Owner login
//    @PostMapping("/login")
//    public ResponseEntity<?> ownerLogin(@RequestBody LoginRequestDto req) {
//        try {
//            boolean valid = ownerService.login(req.getEmail(), req.getPassword());
//
//            if (!valid) {
//                return ResponseEntity.status(401).body(new ErrorResponseDto("Invalid credentials"));
//            }
//
//            String token = jwtUtil.generateToken(req.getEmail(), "OWNER");
//            return ResponseEntity.ok(new LoginResponseDto(req.getEmail(), "OWNER", token));
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(500).body(new ErrorResponseDto("Server error: " + e.getMessage()));
//        }
//    }
//
//    @GetMapping("/me")
//    public ResponseEntity<?> getOwnerDetails(HttpServletRequest request) {
//        String authHeader = request.getHeader("Authorization");
//        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//            return ResponseEntity.status(401)
//                    .body(Map.of("error", "Unauthorized - Token missing"));
//        }
//
//        String token = authHeader.substring(7);
//        String email = jwtUtil.extractUsername(token);
//
//        Owner owner = ownerRepository.findByEmail(email).orElse(null);
//        if (owner == null) {
//            return ResponseEntity.status(404)
//                    .body(Map.of("error", "Owner not found"));
//        }
//
//        List<Turf> turfs = turfRepository.findByOwner(owner);
//
//        List<TurfDTO> turfDTOs = turfs.stream().map(turf -> {
//            TurfDTO dto = new TurfDTO();
//            dto.setTurfId(turf.getTurfId());
//            dto.setTurfName(turf.getTurfName());
//            dto.setPricePerHour(turf.getPricePerHour());
//            dto.setTournamentSlotPrice(turf.getTournamentSlotPrice());
//            dto.setRating(turf.getRating());
//
//            // Convert TurfImage entities to Base64 URLs
//            List<String> imageUrls = turf.getImages() != null ? 
//                turf.getImages().stream()
//                    .map(img -> "data:" + img.getImageContentType() + ";base64," +
//                                Base64.getEncoder().encodeToString(img.getImageData()))
//                    .collect(Collectors.toList())
//                : List.of();
//            dto.setImageUrls(imageUrls);
//
//            return dto;
//        }).collect(Collectors.toList());
//
//        return ResponseEntity.ok(Map.of(
//                "owner", owner,
//                "turfs", turfDTOs
//        ));
//    }
//
//    @PostMapping(value = "/turfs/{turfId}/images", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    public ResponseEntity<?> uploadTurfImages(
//            @PathVariable Long turfId,
//            @RequestParam("images[]") MultipartFile[] images) {
//
//        Turf turf = turfRepository.findById(turfId).orElse(null);
//        if (turf == null) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                    .body(Map.of("error", "Turf not found"));
//        }
//
//        if (images.length > 6) {
//            return ResponseEntity.badRequest()
//                    .body(Map.of("error", "Maximum 6 images allowed"));
//        }
//
//        try {
//            for (MultipartFile file : images) {
//                if (!file.isEmpty()) {
//                    TurfImage img = new TurfImage();
//                    img.setTurf(turf);
//                    img.setImageData(file.getBytes());
//                    img.setImageFileName(file.getOriginalFilename());
//                    img.setImageContentType(file.getContentType());
//                    turfImageRepository.save(img);
//                }
//            }
//
//            List<String> urls = turfImageRepository.findByTurf(turf).stream()
//                    .map(img -> "data:" + img.getImageContentType() +
//                            ";base64," + Base64.getEncoder()
//                            .encodeToString(img.getImageData()))
//                    .collect(Collectors.toList());
//
//            return ResponseEntity.ok(Map.of("images", urls));
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(Map.of("error", "Could not upload images"));
//        }
//    }
//
//    @DeleteMapping("/turfs/{turfId}/images")
//    public ResponseEntity<?> deleteTurfImage(
//            @PathVariable Long turfId,
//            @RequestBody Map<String, String> body) {
//
//        String imageUrl = body.get("imageUrl");
//        if (imageUrl == null) {
//            return ResponseEntity.badRequest()
//                    .body(Map.of("error", "Missing imageUrl"));
//        }
//
//        Turf turf = turfRepository.findById(turfId).orElse(null);
//        if (turf == null) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                    .body(Map.of("error", "Turf not found"));
//        }
//
//        List<TurfImage> images = turfImageRepository.findByTurf(turf);
//        TurfImage toRemove = null;
//        for (TurfImage img : images) {
//            String base64 = "data:" + img.getImageContentType() +
//                    ";base64," + Base64.getEncoder()
//                    .encodeToString(img.getImageData());
//            if (base64.equals(imageUrl)) {
//                toRemove = img;
//                break;
//            }
//        }
//
//        if (toRemove != null) {
//            turfImageRepository.delete(toRemove);
//        }
//
//        List<String> updatedUrls = turfImageRepository.findByTurf(turf).stream()
//                .map(img -> "data:" + img.getImageContentType() +
//                        ";base64," + Base64.getEncoder()
//                        .encodeToString(img.getImageData()))
//                .collect(Collectors.toList());
//
//        return ResponseEntity.ok(Map.of("images", updatedUrls));
//    }
//
//    // <-- NEW METHOD ADDED TO FETCH TURF IMAGES FOR DASHBOARD -->
//    @GetMapping("/turfs/{turfId}/images")
//    public ResponseEntity<?> getTurfImages(@PathVariable Long turfId) {
//        Turf turf = turfRepository.findById(turfId).orElse(null);
//        if (turf == null) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                    .body(Map.of("error", "Turf not found"));
//        }
//
//        List<String> urls = turfImageRepository.findByTurf(turf).stream()
//                .map(img -> "data:" + img.getImageContentType() +
//                        ";base64," + Base64.getEncoder()
//                        .encodeToString(img.getImageData()))
//                .collect(Collectors.toList());
//
//        return ResponseEntity.ok(Map.of("images", urls));
//    }
//}
