//
//
//package com.turfbook.service;
//
//import com.turfbook.dto.TurfDTO;
//import com.turfbook.exception.PendingOwnerNotFoundException;
//import com.turfbook.model.*;
//import com.turfbook.repository.*;
//import com.turfbook.util.EmailService;
//
//import jakarta.transaction.Transactional;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//import java.time.LocalTime;
//import java.util.List;
//import java.util.Optional;
//import java.util.Random;
//import java.util.stream.Collectors;
//
//@Service
//public class AdminService {
//
//    @Autowired
//    private AdminRepository adminRepo;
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
//    private OwnerTempRepository ownerTempRepository;
//
//    @Autowired
//    private TurfRepository turfRepository;
//
//    @Autowired
//    private TurfImageRepository turfImageRepository;
//
//    @Autowired
//    private SlotRepository slotRepository;
//
//    // ---------------- LOGIN ----------------
//    public boolean login(String email, String password) {
//        Optional<Admin> adminOpt = adminRepo.findByEmail(email);
//        return adminOpt.map(admin -> passwordEncoder.matches(password, admin.getPasswordHash()))
//                       .orElse(false);
//    }
//
//    // ---------------- FORGOT PASSWORD → Send OTP ----------------
//    @Transactional
//    public void generateOtp(String email) {
//        Optional<Admin> optional = adminRepo.findByEmail(email);
//        if (optional.isEmpty()) return;
//
//        Admin admin = optional.get();
//        String rawOtp = String.valueOf(100000 + new Random().nextInt(900000));
//        String hashedOtp = passwordEncoder.encode(rawOtp);
//
//        admin.setOtp(hashedOtp);
//        admin.setOtpExpiry(LocalDateTime.now().plusMinutes(5));
//        adminRepo.save(admin);
//
//        emailService.sendEmail(
//                email,
//                "Admin Password Reset OTP",
//                "Your OTP is: " + rawOtp + " (valid for 5 minutes)"
//        );
//    }
//
//    // ---------------- RESET PASSWORD USING OTP ----------------
//    @Transactional
//    public boolean resetPassword(String email, String otp, String newPassword) {
//        Optional<Admin> optional = adminRepo.findByEmail(email);
//        if (optional.isEmpty()) return false;
//
//        Admin admin = optional.get();
//
//        if (admin.getOtp() == null || admin.getOtpExpiry() == null) return false;
//        if (LocalDateTime.now().isAfter(admin.getOtpExpiry())) return false;
//        if (!passwordEncoder.matches(otp, admin.getOtp())) return false;
//
//        admin.setPasswordHash(passwordEncoder.encode(newPassword));
//        admin.setOtp(null);
//        admin.setOtpExpiry(null);
//        adminRepo.save(admin);
//
//        return true;
//    }
//
//    // ---------------- APPROVE OWNER AND CREATE TURF ----------------
//    @Transactional
//    public String approveOwner(Long tempId) {
//
//        OwnerTemp temp = ownerTempRepository.findById(tempId)
//                .orElseThrow(() -> new PendingOwnerNotFoundException(
//                        "Pending owner with ID " + tempId + " not found"));
//
//        // ----------- CREATE OWNER ----------- 
//        Owner owner = createOwnerFromTemp(temp);
//
//        // ----------- CREATE TURF ----------- 
//        Turf turf = createTurfFromTemp(temp, owner);
//
//        // ----------- SAVE IMAGE ----------- 
//        if (temp.getImageData() != null) {
//            saveTurfImage(temp, turf);
//        }
//
//        // ----------- GENERATE SLOTS ----------- 
//        generateSlotsForTurf(turf, LocalDate.now(), 30);
//
//        // ----------- SEND EMAIL ----------- 
//        emailService.sendApprovalEmail(owner.getEmail(), owner.getOwnerName());
//
//        // ----------- DELETE TEMP RECORD ----------- 
//        ownerTempRepository.delete(temp);
//
//        return "Owner approved successfully. Turf, images, slots created.";
//    }
//
//    // ---------------- HELPER METHODS ----------------
//    private Owner createOwnerFromTemp(OwnerTemp temp) {
//        Owner owner = new Owner();
//        owner.setOwnerName(temp.getOwnerName());
//        owner.setContactNo(temp.getContactNo());
//        owner.setEmail(temp.getEmail());
//        owner.setPassword(temp.getPassword()); // already encrypted
//        return ownerRepository.save(owner);
//    }
//
//    private Turf createTurfFromTemp(OwnerTemp temp, Owner owner) {
//        Turf turf = new Turf();
//        turf.setOwner(owner);
//        turf.setTurfName(temp.getTurfName());
//        turf.setTurfSize(temp.getTurfSize());
//        turf.setLocationUrl(temp.getLocationUrl());
//        turf.setState(temp.getState());
//        turf.setCity(temp.getCity());
//        turf.setArea(temp.getArea());
//        turf.setAddress(temp.getAddress());
//        turf.setPricePerHour(temp.getPricePerHour());
//        turf.setDiscount(temp.getDiscount());
////       turf.setTournamentSlotPrice(temp.getTournamentSlotPrice());
//        // Null-safe tournament slot price
//        turf.setTournamentSlotPrice(temp.getTournamentSlotPrice() != null 
//            ? temp.getTournamentSlotPrice() 
//            : 0.0);
//        turf.setAdvancePaymentPercentage(
//                temp.getAdvancePaymentPercentage() != null
//                        ? temp.getAdvancePaymentPercentage()
//                        : 0.0
//        );
//        turf.setIsActive(true);
//        return turfRepository.save(turf);
//    }
//
//    private void saveTurfImage(OwnerTemp temp, Turf turf) {
//        TurfImage img = new TurfImage();
//        img.setTurf(turf);
//        img.setImageData(temp.getImageData());
//        img.setImageFileName(temp.getImageFileName());
//        img.setImageContentType(temp.getImageContentType());
//        turfImageRepository.save(img);
//    }
//
//    private void generateSlotsForTurf(Turf turf, LocalDate startDate, int days) {
//
//        LocalTime start = turf.getOpenTime() != null ? turf.getOpenTime() : LocalTime.of(6, 0);
//        LocalTime end = turf.getCloseTime() != null ? turf.getCloseTime() : LocalTime.of(22, 0);
//
//        double basePrice = turf.getPricePerHour();
//        double discount = turf.getDiscount() != null ? turf.getDiscount() : 0.0;
//        double tournamentPrice = turf.getTournamentSlotPrice();
//        double advancePercent = turf.getAdvancePaymentPercentage();
//
//        for (int i = 0; i < days; i++) {
//
//            LocalDate date = startDate.plusDays(i);
//            LocalTime current = start;
//
//            while (current.isBefore(end)) {
//
//                LocalTime next = current.plusHours(1);
//
//                Slot slot = new Slot();
//                slot.setTurf(turf);
//                slot.setSlotDate(date);
//                slot.setStartTime(current);
//                slot.setEndTime(next);
//                slot.setSlotType(getSlotType(current));
//
//                slot.setBasePrice(basePrice);
//                slot.setDiscountPercent(discount);
//                slot.setFinalPrice(basePrice - (basePrice * discount / 100));
//                slot.setTournamentPrice(tournamentPrice);
//                slot.setAdvancePaymentPercentage(advancePercent);
//                slot.setIsBooked(false);
//
//                slotRepository.save(slot);
//                current = next;
//            }
//        }
//    }
//
//    private String getSlotType(LocalTime time) {
//        if (time.isBefore(LocalTime.NOON)) return "Morning";
//        if (time.isBefore(LocalTime.of(17, 0))) return "Afternoon";
//        if (time.isBefore(LocalTime.of(20, 0))) return "Evening";
//        return "Night";
//    }
//
//}
//

package com.turfbook.service; // Package declaration for admin-related services

import com.turfbook.dto.TurfDTO; // DTO for Turf (not currently used in code)
import com.turfbook.exception.PendingOwnerNotFoundException; // Custom exception for missing pending owner
import com.turfbook.model.*; // Import all model classes (Admin, Owner, OwnerTemp, Turf, Slot, TurfImage, etc.)
import com.turfbook.repository.*; // Import all repository interfaces
import com.turfbook.util.EmailService; // Utility class to send emails

import jakarta.transaction.Transactional; // Ensures methods are transactional
import org.springframework.beans.factory.annotation.Autowired; // For dependency injection
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // For password hashing
import org.springframework.stereotype.Service; // Marks this class as a Spring service

import java.time.LocalDate; // For date handling
import java.time.LocalDateTime; // For timestamps
import java.time.LocalTime; // For time handling
import java.util.List; // For list handling
import java.util.Optional; // For optional values
import java.util.Random; // For OTP generation
import java.util.stream.Collectors; // For stream operations

@Service // Marks this class as a Spring-managed service
public class AdminService {

    @Autowired
    private AdminRepository adminRepo; // Injects Admin repository

    @Autowired
    private EmailService emailService; // Injects Email service

    @Autowired
    private BCryptPasswordEncoder passwordEncoder; // Injects password encoder

    @Autowired
    private OwnerRepository ownerRepository; // Injects Owner repository

    @Autowired
    private OwnerTempRepository ownerTempRepository; // Injects OwnerTemp repository

    @Autowired
    private TurfRepository turfRepository; // Injects Turf repository

    @Autowired
    private TurfImageRepository turfImageRepository; // Injects TurfImage repository

    @Autowired
    private SlotRepository slotRepository; // Injects Slot repository

    // ---------------- LOGIN ----------------
    public boolean login(String email, String password) { // Method to verify admin credentials
        Optional<Admin> adminOpt = adminRepo.findByEmail(email); // Find admin by email
        return adminOpt.map(admin -> passwordEncoder.matches(password, admin.getPasswordHash())) // Compare hashed password
                       .orElse(false); // Return false if admin not found
    }

    // ---------------- FORGOT PASSWORD → Send OTP ----------------
    @Transactional // Ensure OTP operations are transactional
    public void generateOtp(String email) { // Method to generate OTP for admin
        Optional<Admin> optional = adminRepo.findByEmail(email); // Look up admin by email
        if (optional.isEmpty()) return; // Exit if admin not found

        Admin admin = optional.get(); // Get admin object
        String rawOtp = String.valueOf(100000 + new Random().nextInt(900000)); // Generate random 6-digit OTP
        String hashedOtp = passwordEncoder.encode(rawOtp); // Hash OTP before storing

        admin.setOtp(hashedOtp); // Save hashed OTP
        admin.setOtpExpiry(LocalDateTime.now().plusMinutes(5)); // Set OTP expiry to 5 minutes
        adminRepo.save(admin); // Persist changes in DB

        emailService.sendEmail( // Send OTP via email
                email,
                "Admin Password Reset OTP",
                "Your OTP is: " + rawOtp + " (valid for 5 minutes)"
        );
    }

    // ---------------- RESET PASSWORD USING OTP ----------------
    @Transactional // Ensure password reset is transactional
    public boolean resetPassword(String email, String otp, String newPassword) { // Reset password using OTP
        Optional<Admin> optional = adminRepo.findByEmail(email); // Look up admin by email
        if (optional.isEmpty()) return false; // Return false if admin not found

        Admin admin = optional.get(); // Get admin object

        if (admin.getOtp() == null || admin.getOtpExpiry() == null) return false; // Check if OTP exists
        if (LocalDateTime.now().isAfter(admin.getOtpExpiry())) return false; // Check if OTP expired
        if (!passwordEncoder.matches(otp, admin.getOtp())) return false; // Verify OTP

        admin.setPasswordHash(passwordEncoder.encode(newPassword)); // Hash new password
        admin.setOtp(null); // Clear OTP
        admin.setOtpExpiry(null); // Clear OTP expiry
        adminRepo.save(admin); // Save updated admin record

        return true; // Return success
    }

    // ---------------- APPROVE OWNER AND CREATE TURF ----------------
    @Transactional // Ensure approval is transactional
    public String approveOwner(Long tempId) { // Method to approve pending owner

        OwnerTemp temp = ownerTempRepository.findById(tempId) // Fetch pending owner
                .orElseThrow(() -> new PendingOwnerNotFoundException( // Throw if not found
                        "Pending owner with ID " + tempId + " not found"));

        // ----------- CREATE OWNER ----------- 
        Owner owner = createOwnerFromTemp(temp); // Create Owner entity from temp

        // ----------- CREATE TURF ----------- 
        Turf turf = createTurfFromTemp(temp, owner); // Create Turf entity for owner

        // ----------- SAVE IMAGE ----------- 
        if (temp.getImageData() != null) { // If temp has image
            saveTurfImage(temp, turf); // Save image for turf
        }

        // ----------- GENERATE SLOTS ----------- 
        generateSlotsForTurf(turf, LocalDate.now(), 30); // Generate 30 days of slots

        // ----------- SEND EMAIL ----------- 
        emailService.sendApprovalEmail(owner.getEmail(), owner.getOwnerName()); // Notify owner via email

        // ----------- DELETE TEMP RECORD ----------- 
        ownerTempRepository.delete(temp); // Remove temporary owner record

        return "Owner approved successfully. Turf, images, slots created."; // Return success message
    }

    // ---------------- HELPER METHODS ----------------
    private Owner createOwnerFromTemp(OwnerTemp temp) { // Convert temp owner to actual owner
        Owner owner = new Owner();
        owner.setOwnerName(temp.getOwnerName()); // Set name
        owner.setContactNo(temp.getContactNo()); // Set contact
        owner.setEmail(temp.getEmail()); // Set email
        owner.setPassword(temp.getPassword()); // Set password (already hashed)
        return ownerRepository.save(owner); // Save and return owner
    }

    private Turf createTurfFromTemp(OwnerTemp temp, Owner owner) { // Convert temp owner turf to actual turf
        Turf turf = new Turf();
        turf.setOwner(owner); // Set owner
        turf.setTurfName(temp.getTurfName()); // Set turf name
        turf.setTurfSize(temp.getTurfSize()); // Set turf size
        turf.setLocationUrl(temp.getLocationUrl()); // Set location URL
        turf.setState(temp.getState()); // Set state
        turf.setCity(temp.getCity()); // Set city
        turf.setArea(temp.getArea()); // Set area
        turf.setAddress(temp.getAddress()); // Set address
        turf.setPricePerHour(temp.getPricePerHour()); // Set price per hour
        turf.setDiscount(temp.getDiscount()); // Set discount
        turf.setTournamentSlotPrice(temp.getTournamentSlotPrice() != null // Set tournament price safely
            ? temp.getTournamentSlotPrice() 
            : 0.0);
        turf.setAdvancePaymentPercentage( // Set advance payment %
                temp.getAdvancePaymentPercentage() != null
                        ? temp.getAdvancePaymentPercentage()
                        : 0.0
        );
        turf.setIsActive(true); // Mark turf as active
        return turfRepository.save(turf); // Save and return turf
    }

    private void saveTurfImage(OwnerTemp temp, Turf turf) { // Save turf image
        TurfImage img = new TurfImage();
        img.setTurf(turf); // Associate with turf
        img.setImageData(temp.getImageData()); // Set image bytes
        img.setImageFileName(temp.getImageFileName()); // Set filename
        img.setImageContentType(temp.getImageContentType()); // Set content type
        turfImageRepository.save(img); // Persist image
    }

    private void generateSlotsForTurf(Turf turf, LocalDate startDate, int days) { // Generate booking slots

        LocalTime start = turf.getOpenTime() != null ? turf.getOpenTime() : LocalTime.of(6, 0); // Start time
        LocalTime end = turf.getCloseTime() != null ? turf.getCloseTime() : LocalTime.of(22, 0); // End time

        double basePrice = turf.getPricePerHour(); // Regular price
        double discount = turf.getDiscount() != null ? turf.getDiscount() : 0.0; // Discount %
        double tournamentPrice = turf.getTournamentSlotPrice(); // Tournament slot price
        double advancePercent = turf.getAdvancePaymentPercentage(); // Advance % required

        for (int i = 0; i < days; i++) { // Loop over days

            LocalDate date = startDate.plusDays(i); // Current date
            LocalTime current = start; // Start of day

            while (current.isBefore(end)) { // Loop through hours

                LocalTime next = current.plusHours(1); // Next slot end time

                Slot slot = new Slot(); // Create new slot
                slot.setTurf(turf); // Assign turf
                slot.setSlotDate(date); // Set date
                slot.setStartTime(current); // Set start
                slot.setEndTime(next); // Set end
                slot.setSlotType(getSlotType(current)); // Set slot type (Morning/Afternoon/Evening/Night)

                slot.setBasePrice(basePrice); // Regular price
                slot.setDiscountPercent(discount); // Discount %
                slot.setFinalPrice(basePrice - (basePrice * discount / 100)); // Apply discount
                slot.setTournamentPrice(tournamentPrice); // Tournament price
                slot.setAdvancePaymentPercentage(advancePercent); // Advance % required
                slot.setIsBooked(false); // Mark as available

                slotRepository.save(slot); // Save slot
                current = next; // Move to next hour
            }
        }
    }

//    private String getSlotType(LocalTime time) { // Determine slot type based on time
//        if (time.isBefore(LocalTime.NOON)) return "Morning"; // Before 12 PM
//        if (time.isBefore(LocalTime.of(17, 0))) return "Afternoon"; // Before 5 PM
//        if (time.isBefore(LocalTime.of(20, 0))) return "Evening"; // Before 8 PM
//        return "Night"; // After 8 PM
//    }
//    private String getSlotType(LocalTime time) {
//        if (time.isBefore(LocalTime.of(4, 0))) return "Night";              // 00:00 - 03:59
//        if (!time.isBefore(LocalTime.of(4, 0)) && time.isBefore(LocalTime.NOON)) return "Morning";  // 04:00 - 11:59
//        if (!time.isBefore(LocalTime.NOON) && time.isBefore(LocalTime.of(16, 0))) return "Afternoon"; // 12:00 - 15:59
//        if (!time.isBefore(LocalTime.of(16, 0)) && time.isBefore(LocalTime.of(20, 0))) return "Evening"; // 16:00 - 19:59
//        return "Night";  // 20:00 - 23:59
//    }
    //-----
    private String getSlotType(LocalTime time) {

        // Overnight: 00:00 - 03:59
        if (time.isBefore(LocalTime.of(4, 0)))
            return "Overnight";

        // Morning: 04:00 - 11:59
        if (!time.isBefore(LocalTime.of(4, 0)) && time.isBefore(LocalTime.NOON))
            return "Morning";

        // Afternoon: 12:00 - 15:59
        if (!time.isBefore(LocalTime.NOON) && time.isBefore(LocalTime.of(16, 0)))
            return "Afternoon";

        // Evening: 16:00 - 19:59
        if (!time.isBefore(LocalTime.of(16, 0)) && time.isBefore(LocalTime.of(20, 0)))
            return "Evening";

        // Night: 20:00 - 23:59
        return "Night";
    }

    



} 

