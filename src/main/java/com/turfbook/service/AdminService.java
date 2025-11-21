////package com.turfbook.service;
////
////import com.turfbook.exception.PendingOwnerNotFoundException;
////import com.turfbook.model.Admin;
////import com.turfbook.model.Owner;
////import com.turfbook.model.OwnerTemp;
////import com.turfbook.model.Turf;
////import com.turfbook.repository.AdminRepository;
////import com.turfbook.repository.OwnerRepository;
////import com.turfbook.repository.OwnerTempRepository;
////import com.turfbook.util.EmailService;
////
////import jakarta.transaction.Transactional;
////
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
////import org.springframework.stereotype.Service;
////
////import java.time.LocalDateTime;
////import java.util.Optional;
////import java.util.Random;
////
////@Service
////public class AdminService {
////
////    @Autowired
////    private AdminRepository adminRepo;
////
////    @Autowired
////    private EmailService emailService; // Implement simple email sender
////
////    @Autowired
////    private BCryptPasswordEncoder passwordEncoder;
////    
////    
////@Autowired 
////OwnerRepository ownerRepository;
////    
////    @Autowired
////    private OwnerTempRepository ownerTempRepository;
////    // LOGIN
////    public boolean login(String email, String password) {
////        Admin admin = adminRepo.findByEmail(email).orElse(null);
////        if (admin == null) {
////            return false; // Admin not found
////        }
////        // Compare plaintext password with hashed password
////        return passwordEncoder.matches(password, admin.getPasswordHash());
////    }
////
////    @Transactional
////    // FORGOT PASSWORD → Send OTP
////    public void generateOtp(String email) {
////        Optional<Admin> optional = adminRepo.findByEmail(email);
////        if (optional.isEmpty()) return;
////
////        Admin admin = optional.get();
////
////        String rawOtp = String.valueOf(100000 + new Random().nextInt(900000));  // Generate OTP
////        String hashedOtp = passwordEncoder.encode(rawOtp);  // Hash OTP
////
////        admin.setOtp(hashedOtp);
////        admin.setOtpExpiry(LocalDateTime.now().plusMinutes(5)); // Set expiry for 5 minutes
////        adminRepo.save(admin); // Save OTP and expiry time in DB
////
////        // Send OTP to email
////        emailService.sendEmail(
////                email,
////                "Admin Password Reset OTP",
////                "Your OTP is: " + rawOtp + " (valid for 5 minutes)"
////        );
////    }
////    @Transactional
////
////    // RESET PASSWORD USING OTP
////    public boolean resetPassword(String email, String otp, String newPassword) {
////        Optional<Admin> optional = adminRepo.findByEmail(email);
////        if (optional.isEmpty()) return false;
////
////        Admin admin = optional.get();
////
////        // Check if OTP exists and has not expired
////        if (admin.getOtp() == null || admin.getOtpExpiry() == null) return false;
////        if (LocalDateTime.now().isAfter(admin.getOtpExpiry())) return false;
////        if (!passwordEncoder.matches(otp, admin.getOtp())) return false; // Verify OTP
////
////        admin.setPasswordHash(passwordEncoder.encode(newPassword));  // Hash new password
////        admin.setOtp(null);  // Clear OTP after successful reset
////        admin.setOtpExpiry(null);  // Clear OTP expiry
////        adminRepo.save(admin);  // Save updated admin info
////
////        return true;
////    }
////    
////}
//
//
//
//////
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
// 
//
//    // ---------------- LOGIN ----------------
//    public boolean login(String email, String password) {
//        Optional<Admin> adminOpt = adminRepo.findByEmail(email);
//        if (adminOpt.isEmpty()) return false;
//        Admin admin = adminOpt.get();
//        return passwordEncoder.matches(password, admin.getPasswordHash());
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
//    //-------------------------aprove by owner ---------------------------
//    @Transactional
//    public String approveOwner(Long tempId) {
//
//        OwnerTemp temp = ownerTempRepository.findById(tempId)
//                .orElseThrow(() -> new PendingOwnerNotFoundException(
//                        "Pending owner with ID " + tempId + " not found"));
//
//        // ----------- CREATE OWNER -----------
//        Owner owner = new Owner();
//        owner.setOwnerName(temp.getOwnerName());
//        owner.setContactNo(temp.getContactNo());
//        owner.setEmail(temp.getEmail());
//        owner.setPassword(temp.getPassword()); // already encrypted
//        ownerRepository.save(owner);
//
//        // ----------- CREATE TURF -----------
//        Turf turf = new Turf();
//        turf.setOwner(owner);
//        turf.setTurfName(temp.getTurfName());
//        turf.setTurfSize(temp.getTurfSize());
//        turf.setLocationUrl(temp.getLocationUrl());
//        turf.setState(temp.getState());
//        turf.setCity(temp.getCity());
//        turf.setArea(temp.getArea());
//        turf.setAddress(temp.getAddress());
//
//        // Pricing
//        turf.setPricePerHour(temp.getPricePerHour());
//        turf.setDiscount(temp.getDiscount());
//        turf.setTournamentSlotPrice(temp.getTournamentSlotPrice()); // NEW Proper Mapping
//
//        // Advance Payment %
//        turf.setAdvancePaymentPercentage(
//                temp.getAdvancePaymentPercentage() != null
//                        ? temp.getAdvancePaymentPercentage()
//                        : 0.0
//        );
//
//        turf.setIsActive(true);
//        turfRepository.save(turf);
//
//        // ----------- SAVE IMAGE -----------
//        if (temp.getImageData() != null) {
//            TurfImage img = new TurfImage();
//            img.setTurf(turf);
//            img.setImageData(temp.getImageData());
//            img.setImageFileName(temp.getImageFileName());
//            img.setImageContentType(temp.getImageContentType());
//            turfImageRepository.save(img);
//        }
//
//        // ----------- GENERATE SLOTS -----------
//        generateSlotsForTurf(turf, LocalDate.now(), 30);
//
//        // ----------- SEND EMAIL -----------
//        emailService.sendApprovalEmail(owner.getEmail(), owner.getOwnerName());
//
//        // Delete temp record
//        ownerTempRepository.delete(temp);
//
//        return "Owner approved successfully. Turf, image, slots created.";
//    }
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
//                // ---------------- REGULAR PRICE ----------------
//                slot.setBasePrice(basePrice);
//                slot.setDiscountPercent(discount);
//                slot.setFinalPrice(basePrice - (basePrice * discount / 100)); // discount only on regular
//
//                // ---------------- TOURNAMENT PRICE ----------------
//                slot.setTournamentPrice(tournamentPrice); // no discount
//
//                // Advance %
//                slot.setAdvancePaymentPercentage(advancePercent);
//
//                slot.setIsBooked(false);
//
//                slotRepository.save(slot);
//                current = next;
//            }
//        }
//    }
//    private String getSlotType(LocalTime time) {
//        if (time.isBefore(LocalTime.NOON)) return "Morning";
//        if (time.isBefore(LocalTime.of(17, 0))) return "Afternoon";
//        if (time.isBefore(LocalTime.of(20, 0))) return "Evening";
//        return "Night";
//    }
//    
//    
//    
//    //----
//    
//    
//    
//    }
//
//    
//

package com.turfbook.service;

import com.turfbook.dto.TurfDTO;
import com.turfbook.exception.PendingOwnerNotFoundException;
import com.turfbook.model.*;
import com.turfbook.repository.*;
import com.turfbook.util.EmailService;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepo;

    @Autowired
    private EmailService emailService;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private OwnerRepository ownerRepository;

    @Autowired
    private OwnerTempRepository ownerTempRepository;

    @Autowired
    private TurfRepository turfRepository;

    @Autowired
    private TurfImageRepository turfImageRepository;

    @Autowired
    private SlotRepository slotRepository;

    // ---------------- LOGIN ----------------
    public boolean login(String email, String password) {
        Optional<Admin> adminOpt = adminRepo.findByEmail(email);
        return adminOpt.map(admin -> passwordEncoder.matches(password, admin.getPasswordHash()))
                       .orElse(false);
    }

    // ---------------- FORGOT PASSWORD → Send OTP ----------------
    @Transactional
    public void generateOtp(String email) {
        Optional<Admin> optional = adminRepo.findByEmail(email);
        if (optional.isEmpty()) return;

        Admin admin = optional.get();
        String rawOtp = String.valueOf(100000 + new Random().nextInt(900000));
        String hashedOtp = passwordEncoder.encode(rawOtp);

        admin.setOtp(hashedOtp);
        admin.setOtpExpiry(LocalDateTime.now().plusMinutes(5));
        adminRepo.save(admin);

        emailService.sendEmail(
                email,
                "Admin Password Reset OTP",
                "Your OTP is: " + rawOtp + " (valid for 5 minutes)"
        );
    }

    // ---------------- RESET PASSWORD USING OTP ----------------
    @Transactional
    public boolean resetPassword(String email, String otp, String newPassword) {
        Optional<Admin> optional = adminRepo.findByEmail(email);
        if (optional.isEmpty()) return false;

        Admin admin = optional.get();

        if (admin.getOtp() == null || admin.getOtpExpiry() == null) return false;
        if (LocalDateTime.now().isAfter(admin.getOtpExpiry())) return false;
        if (!passwordEncoder.matches(otp, admin.getOtp())) return false;

        admin.setPasswordHash(passwordEncoder.encode(newPassword));
        admin.setOtp(null);
        admin.setOtpExpiry(null);
        adminRepo.save(admin);

        return true;
    }

    // ---------------- APPROVE OWNER AND CREATE TURF ----------------
    @Transactional
    public String approveOwner(Long tempId) {

        OwnerTemp temp = ownerTempRepository.findById(tempId)
                .orElseThrow(() -> new PendingOwnerNotFoundException(
                        "Pending owner with ID " + tempId + " not found"));

        // ----------- CREATE OWNER ----------- 
        Owner owner = createOwnerFromTemp(temp);

        // ----------- CREATE TURF ----------- 
        Turf turf = createTurfFromTemp(temp, owner);

        // ----------- SAVE IMAGE ----------- 
        if (temp.getImageData() != null) {
            saveTurfImage(temp, turf);
        }

        // ----------- GENERATE SLOTS ----------- 
        generateSlotsForTurf(turf, LocalDate.now(), 30);

        // ----------- SEND EMAIL ----------- 
        emailService.sendApprovalEmail(owner.getEmail(), owner.getOwnerName());

        // ----------- DELETE TEMP RECORD ----------- 
        ownerTempRepository.delete(temp);

        return "Owner approved successfully. Turf, images, slots created.";
    }

    // ---------------- HELPER METHODS ----------------
    private Owner createOwnerFromTemp(OwnerTemp temp) {
        Owner owner = new Owner();
        owner.setOwnerName(temp.getOwnerName());
        owner.setContactNo(temp.getContactNo());
        owner.setEmail(temp.getEmail());
        owner.setPassword(temp.getPassword()); // already encrypted
        return ownerRepository.save(owner);
    }

    private Turf createTurfFromTemp(OwnerTemp temp, Owner owner) {
        Turf turf = new Turf();
        turf.setOwner(owner);
        turf.setTurfName(temp.getTurfName());
        turf.setTurfSize(temp.getTurfSize());
        turf.setLocationUrl(temp.getLocationUrl());
        turf.setState(temp.getState());
        turf.setCity(temp.getCity());
        turf.setArea(temp.getArea());
        turf.setAddress(temp.getAddress());
        turf.setPricePerHour(temp.getPricePerHour());
        turf.setDiscount(temp.getDiscount());
//       turf.setTournamentSlotPrice(temp.getTournamentSlotPrice());
        // Null-safe tournament slot price
        turf.setTournamentSlotPrice(temp.getTournamentSlotPrice() != null 
            ? temp.getTournamentSlotPrice() 
            : 0.0);
        turf.setAdvancePaymentPercentage(
                temp.getAdvancePaymentPercentage() != null
                        ? temp.getAdvancePaymentPercentage()
                        : 0.0
        );
        turf.setIsActive(true);
        return turfRepository.save(turf);
    }

    private void saveTurfImage(OwnerTemp temp, Turf turf) {
        TurfImage img = new TurfImage();
        img.setTurf(turf);
        img.setImageData(temp.getImageData());
        img.setImageFileName(temp.getImageFileName());
        img.setImageContentType(temp.getImageContentType());
        turfImageRepository.save(img);
    }

    private void generateSlotsForTurf(Turf turf, LocalDate startDate, int days) {

        LocalTime start = turf.getOpenTime() != null ? turf.getOpenTime() : LocalTime.of(6, 0);
        LocalTime end = turf.getCloseTime() != null ? turf.getCloseTime() : LocalTime.of(22, 0);

        double basePrice = turf.getPricePerHour();
        double discount = turf.getDiscount() != null ? turf.getDiscount() : 0.0;
        double tournamentPrice = turf.getTournamentSlotPrice();
        double advancePercent = turf.getAdvancePaymentPercentage();

        for (int i = 0; i < days; i++) {

            LocalDate date = startDate.plusDays(i);
            LocalTime current = start;

            while (current.isBefore(end)) {

                LocalTime next = current.plusHours(1);

                Slot slot = new Slot();
                slot.setTurf(turf);
                slot.setSlotDate(date);
                slot.setStartTime(current);
                slot.setEndTime(next);
                slot.setSlotType(getSlotType(current));

                slot.setBasePrice(basePrice);
                slot.setDiscountPercent(discount);
                slot.setFinalPrice(basePrice - (basePrice * discount / 100));
                slot.setTournamentPrice(tournamentPrice);
                slot.setAdvancePaymentPercentage(advancePercent);
                slot.setIsBooked(false);

                slotRepository.save(slot);
                current = next;
            }
        }
    }

    private String getSlotType(LocalTime time) {
        if (time.isBefore(LocalTime.NOON)) return "Morning";
        if (time.isBefore(LocalTime.of(17, 0))) return "Afternoon";
        if (time.isBefore(LocalTime.of(20, 0))) return "Evening";
        return "Night";
    }

}

