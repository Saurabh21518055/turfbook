//package com.turfbook.service;
//
//
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.turfbook.dto.OwnerRegistrationDto;
//import com.turfbook.model.Owner;
//import com.turfbook.model.OwnerTemp;
//import com.turfbook.model.Turf;
//import com.turfbook.repository.OwnerRepository;
//import com.turfbook.repository.OwnerTempRepository;
//import com.turfbook.repository.TurfRepository;
//import com.turfbook.util.EmailService;
//import jakarta.transaction.Transactional;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.IOException;
//import java.util.Optional;
//
//@Service
//public class OwnerService {
//
//    @Autowired
//    private OwnerTempRepository ownerTempRepository;
//
//    @Autowired
//    private EmailService emailService;
//
//    @Autowired
//    private BCryptPasswordEncoder passwordEncoder;
//    
//    @Autowired
//    private OwnerRepository ownerRepository;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//    
//    @Autowired
//    TurfRepository turfrepository;
//
//    @Transactional
//    public String registerOwner(OwnerRegistrationDto dto, MultipartFile image) {
//        if (ownerTempRepository.findByEmail(dto.getEmail()).isPresent()) {
//            throw new RuntimeException("Owner already registered with email: " + dto.getEmail());
//        }
//
//        OwnerTemp temp = new OwnerTemp();
//        temp.setOwnerName(dto.getOwnerName());
//        temp.setContactNo(dto.getContactNo());
//        temp.setEmail(dto.getEmail());
//        temp.setPassword(passwordEncoder.encode(dto.getPassword()));
//        temp.setTurfName(dto.getTurfName());
//        temp.setTurfSize(dto.getTurfSize());
//        temp.setLocationUrl(dto.getLocationUrl());
//        temp.setState(dto.getState());
//        temp.setCity(dto.getCity());
//        temp.setArea(dto.getArea());
//        temp.setAddress(dto.getAddress());
//        temp.setPricePerHour(dto.getPricePerHour());
//        temp.setDiscount(dto.getDiscount());
//        temp.setTournamentSlotPrice(dto.getTournamentSlotPrice());
//        temp.setIsApproved(false);
//      temp.setAdvancePaymentPercentage(dto.getAdvancePaymentPercentage());
//        // Save image
//        if (image != null && !image.isEmpty()) {
//            try {
//                temp.setImageData(image.getBytes());
//                temp.setImageFileName(image.getOriginalFilename());
//                temp.setImageContentType(image.getContentType());
//            } catch (IOException e) {
//                throw new RuntimeException("Failed to read uploaded image", e);
//            }
//        }
//
//        ownerTempRepository.save(temp);
//        emailService.sendPendingApprovalEmail(dto.getEmail(), dto.getOwnerName());
//        return "Owner registration submitted and pending admin approval.";
//    }
//
//    public ResponseEntity<byte[]> getTempOwnerImage(Long id) {
//        Optional<OwnerTemp> opt = ownerTempRepository.findById(id);
//        if (opt.isEmpty() || opt.get().getImageData() == null) {
//            return ResponseEntity.notFound().build();
//        }
//        OwnerTemp t = opt.get();
//        String contentType = t.getImageContentType() != null ? t.getImageContentType() : MediaType.IMAGE_JPEG_VALUE;
//        return ResponseEntity.ok()
//                .header("Content-Disposition", "inline; filename=\"" + (t.getImageFileName() == null ? "image" : t.getImageFileName()) + "\"")
//                .contentType(MediaType.parseMediaType(contentType))
//                .body(t.getImageData());
//    }
//
//    public boolean login(String email, String password) {
//        Optional<Owner> optionalOwner = ownerRepository.findByEmail(email);
//
//        if (optionalOwner.isEmpty()) {
//            return false;  // Owner not found
//        }
//
//        // Check if password matches
//        Owner owner = optionalOwner.get();
//        return passwordEncoder.matches(password, owner.getPassword());
//    }
////    public OwnerRegistrationDto getOwnerByEmail(String email) {
////        Optional<Owner> optOwner = ownerRepository.findByEmail(email);
////        if (optOwner.isEmpty()) return null;
////
////        Owner owner = optOwner.get();
////
////        // Assuming you have a method to get Turf(s) for an owner:
////        Turf turf = (Turf) turfrepository.findByOwner(owner);
////        // or if one owner has many turfs, you can get the first turf or handle accordingly
////
////        OwnerRegistrationDto dto = new OwnerRegistrationDto();
////        dto.setOwnerName(owner.getOwnerName());
////        dto.setContactNo(owner.getContactNo());
////        dto.setEmail(owner.getEmail());
////
////        if (turf != null) {
////            dto.setTurfName(turf.getTurfName());
////            dto.setTurfSize(turf.getTurfSize());
////            dto.setLocationUrl(turf.getLocationUrl());
////            dto.setState(turf.getState());
////            dto.setCity(turf.getCity());
////            dto.setArea(turf.getArea());
////            dto.setAddress(turf.getAddress());
////            dto.setPricePerHour(turf.getPricePerHour());
////            dto.setDiscount(turf.getDiscount());
////            dto.setTournamentSlotPrice(turf.getTournamentSlotPrice());
////            dto.setAdvancePaymentPercentage(owner.getAdvancePaymentPercentage().floatValue());
////
////        }
////
////        return dto;
////    }
//
//
//
//}
//

package com.turfbook.service; // Service layer package

import com.fasterxml.jackson.databind.ObjectMapper; // For converting objects to/from JSON
import com.turfbook.dto.OwnerRegistrationDto; // DTO for owner registration
import com.turfbook.model.Owner; // Owner entity
import com.turfbook.model.OwnerTemp; // Temporary owner entity (pending approval)
import com.turfbook.model.Turf; // Turf entity
import com.turfbook.repository.OwnerRepository; // Repository for Owner
import com.turfbook.repository.OwnerTempRepository; // Repository for OwnerTemp
import com.turfbook.repository.TurfRepository; // Repository for Turf
import com.turfbook.util.EmailService; // Email sending service
import jakarta.transaction.Transactional; // For handling database transactions
import org.springframework.beans.factory.annotation.Autowired; // Auto wiring dependency
import org.springframework.http.MediaType; // For setting content type
import org.springframework.http.ResponseEntity; // To return HTTP responses
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // For encrypting passwords
import org.springframework.stereotype.Service; // Marks this as a service component
import org.springframework.web.multipart.MultipartFile; // Handles uploaded image files

import java.io.IOException; // For handling file reading errors
import java.util.Optional; // Optional for null-safe operations

@Service // Indicates this is a service class
public class OwnerService {

    @Autowired
    private OwnerTempRepository ownerTempRepository; // Repo for temporary owners waiting approval

    @Autowired
    private EmailService emailService; // Sends notification emails

    @Autowired
    private BCryptPasswordEncoder passwordEncoder; // Encrypts passwords
    
    @Autowired
    private OwnerRepository ownerRepository; // Repo for approved owners

    @Autowired
    private ObjectMapper objectMapper; // Converts JSON → Java object
    
    @Autowired
    TurfRepository turfrepository; // Repo for turf details

    @Transactional // Ensures DB operations are done safely
    public String registerOwner(OwnerRegistrationDto dto, MultipartFile image) {
        if (ownerTempRepository.findByEmail(dto.getEmail()).isPresent()) { // Check if email already exists
            throw new RuntimeException("Owner already registered with email: " + dto.getEmail()); // Throw error
        }

        OwnerTemp temp = new OwnerTemp(); // Create new temp owner
        temp.setOwnerName(dto.getOwnerName()); // Set owner name
        temp.setContactNo(dto.getContactNo()); // Set contact number
        temp.setEmail(dto.getEmail()); // Set email
        temp.setPassword(passwordEncoder.encode(dto.getPassword())); // Encrypt and set password
        temp.setTurfName(dto.getTurfName()); // Set turf name
        temp.setTurfSize(dto.getTurfSize()); // Set turf size
        temp.setLocationUrl(dto.getLocationUrl()); // Set location URL
        temp.setState(dto.getState()); // Set state
        temp.setCity(dto.getCity()); // Set city
        temp.setArea(dto.getArea()); // Set area
        temp.setAddress(dto.getAddress()); // Set full address
        temp.setPricePerHour(dto.getPricePerHour()); // Set price per hour
        temp.setDiscount(dto.getDiscount()); // Set discount
        temp.setTournamentSlotPrice(dto.getTournamentSlotPrice()); // Set tournament price
        temp.setIsApproved(false); // Mark as not approved yet
        temp.setAdvancePaymentPercentage(dto.getAdvancePaymentPercentage()); // Set advance payment %

        if (image != null && !image.isEmpty()) { // If image is provided
            try {
                temp.setImageData(image.getBytes()); // Save image data
                temp.setImageFileName(image.getOriginalFilename()); // Save file name
                temp.setImageContentType(image.getContentType()); // Save file type
            } catch (IOException e) { // If reading file fails
                throw new RuntimeException("Failed to read uploaded image", e); // Throw error
            }
        }

        ownerTempRepository.save(temp); // Save temp owner to DB
        emailService.sendPendingApprovalEmail(dto.getEmail(), dto.getOwnerName()); // Notify owner via email
        return "Owner registration submitted and pending admin approval."; // Return success message
    }

    public ResponseEntity<byte[]> getTempOwnerImage(Long id) {
        Optional<OwnerTemp> opt = ownerTempRepository.findById(id); // Find temp owner by ID
        if (opt.isEmpty() || opt.get().getImageData() == null) { // If no image found
            return ResponseEntity.notFound().build(); // Return 404
        }
        OwnerTemp t = opt.get(); // Get owner object
        String contentType = t.getImageContentType() != null ? t.getImageContentType() : MediaType.IMAGE_JPEG_VALUE; // Set default content type
        return ResponseEntity.ok()
                .header("Content-Disposition", "inline; filename=\"" + (t.getImageFileName() == null ? "image" : t.getImageFileName()) + "\"") // Set file name
                .contentType(MediaType.parseMediaType(contentType)) // Set media type
                .body(t.getImageData()); // Return image data
    }

    public boolean login(String email, String password) {
        Optional<Owner> optionalOwner = ownerRepository.findByEmail(email); // Check if owner exists

        if (optionalOwner.isEmpty()) { // If not found
            return false;  // Return login failure
        }

        Owner owner = optionalOwner.get(); // Get owner
        return passwordEncoder.matches(password, owner.getPassword()); // Compare password with encrypted version
    }

//    public OwnerRegistrationDto getOwnerByEmail(String email) { // Get owner info using email
//        Optional<Owner> optOwner = ownerRepository.findByEmail(email); // Fetch owner
//        if (optOwner.isEmpty()) return null; // If not found return null
//
//        Owner owner = optOwner.get(); // Owner object
//
//        Turf turf = (Turf) turfrepository.findByOwner(owner); // Fetch turf for owner
//
//        OwnerRegistrationDto dto = new OwnerRegistrationDto(); // Prepare response DTO
//        dto.setOwnerName(owner.getOwnerName()); // Owner name
//        dto.setContactNo(owner.getContactNo()); // Contact number
//        dto.setEmail(owner.getEmail()); // Owner email
//
//        if (turf != null) { // If turf exists
//            dto.setTurfName(turf.getTurfName()); // Turf name
//            dto.setTurfSize(turf.getTurfSize()); // Turf size
//            dto.setLocationUrl(turf.getLocationUrl()); // Location URL
//            dto.setState(turf.getState()); // State
//            dto.setCity(turf.getCity()); // City
//            dto.setArea(turf.getArea()); // Area
//            dto.setAddress(turf.getAddress()); // Address
//            dto.setPricePerHour(turf.getPricePerHour()); // Hourly price
//            dto.setDiscount(turf.getDiscount()); // Discount
//            dto.setTournamentSlotPrice(turf.getTournamentSlotPrice()); // Tournament price
//            dto.setAdvancePaymentPercentage(owner.getAdvancePaymentPercentage().floatValue()); // Advance payment %
//        }
//
//        return dto; // Return DTO
//    }

}

