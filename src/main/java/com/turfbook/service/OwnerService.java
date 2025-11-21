package com.turfbook.service;



import com.fasterxml.jackson.databind.ObjectMapper;
import com.turfbook.dto.OwnerRegistrationDto;
import com.turfbook.model.Owner;
import com.turfbook.model.OwnerTemp;
import com.turfbook.model.Turf;
import com.turfbook.repository.OwnerRepository;
import com.turfbook.repository.OwnerTempRepository;
import com.turfbook.repository.TurfRepository;
import com.turfbook.util.EmailService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@Service
public class OwnerService {

    @Autowired
    private OwnerTempRepository ownerTempRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    
    @Autowired
    private OwnerRepository ownerRepository;

    @Autowired
    private ObjectMapper objectMapper;
    
    @Autowired
    TurfRepository turfrepository;

    @Transactional
    public String registerOwner(OwnerRegistrationDto dto, MultipartFile image) {
        if (ownerTempRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Owner already registered with email: " + dto.getEmail());
        }

        OwnerTemp temp = new OwnerTemp();
        temp.setOwnerName(dto.getOwnerName());
        temp.setContactNo(dto.getContactNo());
        temp.setEmail(dto.getEmail());
        temp.setPassword(passwordEncoder.encode(dto.getPassword()));
        temp.setTurfName(dto.getTurfName());
        temp.setTurfSize(dto.getTurfSize());
        temp.setLocationUrl(dto.getLocationUrl());
        temp.setState(dto.getState());
        temp.setCity(dto.getCity());
        temp.setArea(dto.getArea());
        temp.setAddress(dto.getAddress());
        temp.setPricePerHour(dto.getPricePerHour());
        temp.setDiscount(dto.getDiscount());
        temp.setTournamentSlotPrice(dto.getTournamentSlotPrice());
        temp.setIsApproved(false);
      temp.setAdvancePaymentPercentage(dto.getAdvancePaymentPercentage());
        // Save image
        if (image != null && !image.isEmpty()) {
            try {
                temp.setImageData(image.getBytes());
                temp.setImageFileName(image.getOriginalFilename());
                temp.setImageContentType(image.getContentType());
            } catch (IOException e) {
                throw new RuntimeException("Failed to read uploaded image", e);
            }
        }

        ownerTempRepository.save(temp);
        emailService.sendPendingApprovalEmail(dto.getEmail(), dto.getOwnerName());
        return "Owner registration submitted and pending admin approval.";
    }

    public ResponseEntity<byte[]> getTempOwnerImage(Long id) {
        Optional<OwnerTemp> opt = ownerTempRepository.findById(id);
        if (opt.isEmpty() || opt.get().getImageData() == null) {
            return ResponseEntity.notFound().build();
        }
        OwnerTemp t = opt.get();
        String contentType = t.getImageContentType() != null ? t.getImageContentType() : MediaType.IMAGE_JPEG_VALUE;
        return ResponseEntity.ok()
                .header("Content-Disposition", "inline; filename=\"" + (t.getImageFileName() == null ? "image" : t.getImageFileName()) + "\"")
                .contentType(MediaType.parseMediaType(contentType))
                .body(t.getImageData());
    }

    public boolean login(String email, String password) {
        Optional<Owner> optionalOwner = ownerRepository.findByEmail(email);

        if (optionalOwner.isEmpty()) {
            return false;  // Owner not found
        }

        // Check if password matches
        Owner owner = optionalOwner.get();
        return passwordEncoder.matches(password, owner.getPassword());
    }
//    public OwnerRegistrationDto getOwnerByEmail(String email) {
//        Optional<Owner> optOwner = ownerRepository.findByEmail(email);
//        if (optOwner.isEmpty()) return null;
//
//        Owner owner = optOwner.get();
//
//        // Assuming you have a method to get Turf(s) for an owner:
//        Turf turf = (Turf) turfrepository.findByOwner(owner);
//        // or if one owner has many turfs, you can get the first turf or handle accordingly
//
//        OwnerRegistrationDto dto = new OwnerRegistrationDto();
//        dto.setOwnerName(owner.getOwnerName());
//        dto.setContactNo(owner.getContactNo());
//        dto.setEmail(owner.getEmail());
//
//        if (turf != null) {
//            dto.setTurfName(turf.getTurfName());
//            dto.setTurfSize(turf.getTurfSize());
//            dto.setLocationUrl(turf.getLocationUrl());
//            dto.setState(turf.getState());
//            dto.setCity(turf.getCity());
//            dto.setArea(turf.getArea());
//            dto.setAddress(turf.getAddress());
//            dto.setPricePerHour(turf.getPricePerHour());
//            dto.setDiscount(turf.getDiscount());
//            dto.setTournamentSlotPrice(turf.getTournamentSlotPrice());
//            dto.setAdvancePaymentPercentage(owner.getAdvancePaymentPercentage().floatValue());
//
//        }
//
//        return dto;
//    }



}

