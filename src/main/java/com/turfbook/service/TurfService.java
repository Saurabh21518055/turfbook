package com.turfbook.service;

import com.turfbook.dto.TurfDTO;
import com.turfbook.dto.TurfDetailsDTO;
import com.turfbook.model.Turf;
import com.turfbook.model.TurfImage;
import com.turfbook.repository.TurfRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TurfService {

    @Autowired
    private TurfRepository turfRepository;

//    public List<TurfDTO> getAllApprovedTurfs() {
//        // Fetch active turfs
//        List<Turf> turfs = turfRepository.findByIsActiveTrue();
//
//        // Map turfs to TurfDTO
//        return turfs.stream()
//                .map(turf -> {
//                    TurfDTO dto = new TurfDTO();
//                    dto.setTurfId(turf.getTurfId());
//                    dto.setTurfName(turf.getTurfName());
//                    dto.setLocation(turf.getArea() + ", " + turf.getCity());
//                    dto.setPricePerHour(turf.getPricePerHour());
//                    dto.setDiscount(turf.getDiscount());
//                    dto.setTournamentSlotPrice(turf.getTournamentSlotPrice());
//                    dto.setRating(turf.getRating());
//
//                    // Facilities (hardcoded for now or fetched from related database entries)
//                    dto.setFacilities(List.of("Parking", "Floodlights")); // Example, you could extend this with actual DB fields
//
//                    // Map images (if any)
//                    if (turf.getImages() != null) {
//                        List<String> imageUrls = turf.getImages().stream()
//                                .map(img -> "/path-to-images/" + img.getImageFileName()) // Example: Adjust the base path as needed
//                                .collect(Collectors.toList());
//                        dto.setImageUrls(imageUrls);
//                    }
//
//                    return dto;
//                })
//                .collect(Collectors.toList());
//    }
    
//    public List<TurfDTO> getAllApprovedTurfs() {
//        // Fetch active turfs
//        List<Turf> turfs = turfRepository.findByIsActiveTrue();
//
//        // Map turfs to TurfDTO
//        return turfs.stream()
//                .map(turf -> {
//                    TurfDTO dto = new TurfDTO();
//                    dto.setTurfId(turf.getTurfId());
//                    dto.setTurfName(turf.getTurfName());
//                    dto.setLocation(turf.getArea() + ", " + turf.getCity());
//                    dto.setPricePerHour(turf.getPricePerHour());
//                    dto.setDiscount(turf.getDiscount());
//                    dto.setTournamentSlotPrice(turf.getTournamentSlotPrice());
//                    dto.setRating(turf.getRating());
//                    dto.setFacilities(List.of("Parking", "Floodlights")); // Example, you could extend this with actual DB fields
//
//                    // Map images (if any)
//                    if (turf.getImages() != null && !turf.getImages().isEmpty()) {
//                        List<String> imageUrls = turf.getImages().stream()
//                                .map(img -> {
//                                    // Convert imageData byte[] to Base64 string
//                                    String base64Image = Base64.getEncoder().encodeToString(img.getImageData());
//                                    return "data:" + img.getImageContentType() + ";base64," + base64Image;
//                                })
//                                .collect(Collectors.toList());
//                        dto.setImageUrls(imageUrls);
//                    }
//
//                    return dto;
//                })
//                .collect(Collectors.toList());
//    }
    
    public List<TurfDTO> getAllApprovedTurfs() {
        // Fetch active turfs
        List<Turf> turfs = turfRepository.findByIsActiveTrue();

        // Map turfs to TurfDTO
        return turfs.stream()
                .map(turf -> {
                    TurfDTO dto = new TurfDTO();
                    dto.setTurfId(turf.getTurfId());
                    dto.setTurfName(turf.getTurfName());
                    dto.setLocation(turf.getArea() + ", " + turf.getCity());
//                    String location = turf.getArea() + ", " + turf.getCity();
//                    dto.setLocation(location); // Ensure both city and area are included

                    dto.setPricePerHour(turf.getPricePerHour());
                    dto.setDiscount(turf.getDiscount());
                    dto.setTournamentSlotPrice(turf.getTournamentSlotPrice());
                    dto.setRating(turf.getRating());
                    dto.setFacilities(List.of("Parking", "Floodlights")); // Example, extend as needed

                    double discountedPrice = turf.getPricePerHour() * (1 - (turf.getDiscount() / 100.0));
                    dto.setDiscountedPrice(discountedPrice); // Set the discounted price

                    // Map images (only the first image)
                    if (turf.getImages() != null && !turf.getImages().isEmpty()) {
                        // Fetch the first image and convert it to Base64
                        TurfImage firstImage = turf.getImages().get(0);
                        String base64Image = Base64.getEncoder().encodeToString(firstImage.getImageData());
                        String imageUrl = "data:" + firstImage.getImageContentType() + ";base64," + base64Image;
                        dto.setImageUrls(List.of(imageUrl)); // Return only the first image
                    }
                  

                    return dto;
                })
                .collect(Collectors.toList());
    }

   
    public TurfDetailsDTO getTurfById(Long id) {

        Turf turf = turfRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Turf not found"));

        TurfDetailsDTO dto = new TurfDetailsDTO();

        dto.setTurfId(turf.getTurfId());
        dto.setTurfName(turf.getTurfName());
        dto.setLocation(turf.getArea() + ", " + turf.getCity());
        dto.setPricePerHour(turf.getPricePerHour());
        dto.setDiscount(turf.getDiscount());
        dto.setTournamentSlotPrice(turf.getTournamentSlotPrice());
        dto.setRating(turf.getRating());

        // DISCOUNTED PRICE
        double discountedPrice = turf.getPricePerHour() * 
            (1 - (turf.getDiscount() / 100.0));
        dto.setDiscountedPrice(discountedPrice);

        // STATIC DESCRIPTION
        dto.setDescription("This turf is well maintained and perfect for football, cricket, and practice sessions. Premium lighting and quality grass.");

        // STATIC FACILITIES
        dto.setFacilities(List.of(
                "Parking",
                "Floodlights",
                "Drinking Water",
                "Changing Rooms",
                "Washrooms"
        ));

        // STATIC REVIEWS
        dto.setReviews(List.of(
                "Great turf, very well maintained!",
                "Lighting is very good for night matches.",
                "Affordable pricing and friendly staff!"
        ));

        // IMAGES — convert from DB to Base64
        if (turf.getImages() != null && !turf.getImages().isEmpty()) {
            List<String> images = turf.getImages().stream()
                    .map(img -> {
                        String base64 = Base64.getEncoder()
                                .encodeToString(img.getImageData());
                        return "data:" + img.getImageContentType() + ";base64," + base64;
                    })
                    .toList();
            dto.setImageUrls(images);
        } else {
            dto.setImageUrls(List.of());
        }

        // GOOGLE MAP URL
//        dto.setMapUrl("https://www.google.com/maps?q=" + 
//            dto.getLocation().replace(" ", "+"));
        dto.setMapUrl(turf.getLocationUrl());
        return dto;
    }

    

    
}
