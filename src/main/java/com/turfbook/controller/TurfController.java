package com.turfbook.controller;

import com.turfbook.dto.EditTurfRequestDto;
//import com.turfbook.dto.EditTurfRequestDto;
import com.turfbook.dto.TurfDTO;
import com.turfbook.dto.TurfDetailsDTO;
import com.turfbook.model.Slot;
import com.turfbook.model.Turf;
import com.turfbook.repository.SlotRepository;
import com.turfbook.repository.TurfRepository;
import com.turfbook.service.TurfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/turfs")
public class TurfController {

    @Autowired
    private TurfService turfService;
    
    @Autowired TurfRepository turfRepository;
    
    @Autowired SlotRepository slotRepository;

    @GetMapping("/approved")//shows aproved turf in available turfs
    public List<TurfDTO> getApprovedTurfs() {
        return turfService.getAllApprovedTurfs();
    }
   
    @GetMapping("/{id}")// click on availble details .. it fetch details of that turf
    public TurfDetailsDTO getTurfDetails(@PathVariable Long id) {
        return turfService.getTurfById(id);
    }


//   @GetMapping("edit_turf/{turfId}")
//    public ResponseEntity<EditTurfRequestDto> getTurfDetailsForEdit(@PathVariable Long turfId) {
//        Turf turf = turfRepository.findById(turfId)
//                .orElseThrow(() -> new RuntimeException("Turf not found"));
//
//        EditTurfRequestDto dto = new EditTurfRequestDto();
//        dto.setTurfName(turf.getTurfName());
//        dto.setTurfSize(turf.getTurfSize());
//        dto.setLocationUrl(turf.getLocationUrl());
//        dto.setPricePerHour(turf.getPricePerHour());
//        dto.setDiscount(turf.getDiscount() != null ? turf.getDiscount().intValue() : null);
//        dto.setAdvancePaymentPercentage(turf.getAdvancePaymentPercentage() != null ? turf.getAdvancePaymentPercentage().intValue() : null);
//        dto.setTournamentPrice(turf.getTournamentSlotPrice());
//
//        // Suppose you want prices for a particular date, e.g., today or a fixed date.
//        LocalDate slotDate = LocalDate.now(); // or any date you want
//
//        // Fetch prices by slot type
//        dto.setMorningPrice(fetchSlotPrice(turfId, "Morning", slotDate));
//        dto.setAfternoonPrice(fetchSlotPrice(turfId, "Afternoon", slotDate));
//        dto.setEveningPrice(fetchSlotPrice(turfId, "Evening", slotDate));
//        dto.setNightPrice(fetchSlotPrice(turfId, "Night", slotDate));
//
//        return ResponseEntity.ok(dto);
//    }
//
//    private Double fetchSlotPrice(Long turfId, String slotType, LocalDate slotDate) {
//        List<Slot> slots = slotRepository.findSlotsByTurfIdAndTypeAndDate(turfId, slotType, slotDate);
//        if (slots.isEmpty()) return null;
//        // Assuming the first slot’s finalPrice as the price for that slot type
//        return slots.get(0).getFinalPrice();
//    }
//
//
//    
//
//    @PutMapping("update-turf/{turfId}")
//    public ResponseEntity<String> updateTurf(@PathVariable Long turfId,
//                                             @RequestBody EditTurfRequestDto dto) {
//
//        // 1️⃣ Fetch turf
//        Turf turf = turfRepository.findById(turfId)
//                .orElseThrow(() -> new RuntimeException("Turf not found"));
//
//        // 2️⃣ Update turf fields
//        turf.setTurfName(dto.getTurfName());
//        turf.setTurfSize(dto.getTurfSize());
//        turf.setLocationUrl(dto.getLocationUrl());
//        turf.setPricePerHour(dto.getPricePerHour());
//        turf.setDiscount(dto.getDiscount() != null ? dto.getDiscount().floatValue() : null);
//        turf.setAdvancePaymentPercentage(dto.getAdvancePaymentPercentage() != null ? dto.getAdvancePaymentPercentage().doubleValue() : null);
//        turf.setTournamentSlotPrice(dto.getTournamentPrice());
//
//        turfRepository.save(turf);
//
//        // 3️⃣ Update slots by type if owner provided a price for that type
//        updateSlotPrice(turf, "Morning", dto.getMorningPrice());
//        updateSlotPrice(turf, "Afternoon", dto.getAfternoonPrice());
//        updateSlotPrice(turf, "Evening", dto.getEveningPrice());
//        updateSlotPrice(turf, "Night", dto.getNightPrice());
//
//        return ResponseEntity.ok("Turf and slot prices updated successfully");
//    }
//
//
//    private void updateSlotPrice(Turf turf, String slotType, Double newPrice) {
//
//        List<Slot> slots = slotRepository.findSlotsByTurfIdAndSlotType(turf.getTurfId(), slotType);
//        if (slots.isEmpty()) return;
//
//        for (Slot slot : slots) {
//
//            Double basePrice;
//
//            if (newPrice != null && newPrice > 0) {
//                // 1️⃣ Owner set custom price → DO NOT apply discount
//                basePrice = newPrice;
//                slot.setBasePrice(newPrice);
//
//                slot.setDiscountPercent(0.0);  // No discount
//                slot.setFinalPrice(basePrice); // final = base
//            }
//            else {
//                // 2️⃣ Owner did NOT set price → Use turf price_per_hour + APPLY DISCOUNT
//                basePrice = turf.getPricePerHour();
//                slot.setBasePrice(basePrice);
//
//                Double discount = turf.getDiscount() != null ? turf.getDiscount().doubleValue() : 0.0;
//                slot.setDiscountPercent(discount);
//
//                // Apply discount
//                slot.setFinalPrice(basePrice * (1 - discount / 100));
//            }
//
//            // Sync tournament & advance %
//            slot.setTournamentPrice(turf.getTournamentSlotPrice());
//            slot.setAdvancePaymentPercentage(turf.getAdvancePaymentPercentage());
//        }
//
//        slotRepository.saveAll(slots);
//    }
//    
    

    
   
        // ==================== FETCH TURF FOR EDIT ====================
        @GetMapping("edit_turf/{turfId}")
        public ResponseEntity<EditTurfRequestDto> getTurfDetailsForEdit(@PathVariable Long turfId) {
            Turf turf = turfRepository.findById(turfId)
                    .orElseThrow(() -> new RuntimeException("Turf not found"));

            EditTurfRequestDto dto = new EditTurfRequestDto();
            dto.setTurfName(turf.getTurfName());
            dto.setTurfSize(turf.getTurfSize());
            dto.setLocationUrl(turf.getLocationUrl());
            dto.setPricePerHour(turf.getPricePerHour());
            dto.setDiscount(turf.getDiscount() != null ? turf.getDiscount().intValue() : null);
            dto.setAdvancePaymentPercentage(turf.getAdvancePaymentPercentage() != null ? turf.getAdvancePaymentPercentage().intValue() : null);
            dto.setTournamentPrice(turf.getTournamentSlotPrice());

            LocalDate slotDate = LocalDate.now();

            // Fetch slot prices
            dto.setMorningPrice(fetchSlotPrice(turfId, "Morning", slotDate));
            dto.setAfternoonPrice(fetchSlotPrice(turfId, "Afternoon", slotDate));
            dto.setEveningPrice(fetchSlotPrice(turfId, "Evening", slotDate));
            dto.setNightPrice(fetchSlotPrice(turfId, "Night", slotDate));
            dto.setOvernightPrice(fetchSlotPrice(turfId, "Overnight", slotDate)); // ✅ Overnight

            return ResponseEntity.ok(dto);
        }

        // ==================== HELPER TO FETCH SLOT PRICE ====================
        private Double fetchSlotPrice(Long turfId, String slotType, LocalDate slotDate) {
            List<Slot> slots = slotRepository.findSlotsByTurfIdAndTypeAndDate(turfId, slotType, slotDate);
            if (slots.isEmpty()) return null;
            return slots.get(0).getFinalPrice();
        }

        // ==================== UPDATE TURF ====================
        @PutMapping("update-turf/{turfId}")
        public ResponseEntity<String> updateTurf(@PathVariable Long turfId,
                                                 @RequestBody EditTurfRequestDto dto) {

            Turf turf = turfRepository.findById(turfId)
                    .orElseThrow(() -> new RuntimeException("Turf not found"));

            // Update basic turf fields
            turf.setTurfName(dto.getTurfName());
            turf.setTurfSize(dto.getTurfSize());
            turf.setLocationUrl(dto.getLocationUrl());
            turf.setPricePerHour(dto.getPricePerHour());
            turf.setDiscount(dto.getDiscount() != null ? dto.getDiscount().floatValue() : null);
            turf.setAdvancePaymentPercentage(dto.getAdvancePaymentPercentage() != null ? dto.getAdvancePaymentPercentage().doubleValue() : null);
            turf.setTournamentSlotPrice(dto.getTournamentPrice());

            turfRepository.save(turf);

            // Update slot prices including Overnight
            updateSlotPrice(turf, "Morning", dto.getMorningPrice());
            updateSlotPrice(turf, "Afternoon", dto.getAfternoonPrice());
            updateSlotPrice(turf, "Evening", dto.getEveningPrice());
            updateSlotPrice(turf, "Night", dto.getNightPrice());
            updateSlotPrice(turf, "Overnight", dto.getOvernightPrice()); // ✅ Overnight

            return ResponseEntity.ok("Turf and slot prices updated successfully");
        }

        // ==================== HELPER TO UPDATE SLOT PRICE ====================
        private void updateSlotPrice(Turf turf, String slotType, Double newPrice) {
            List<Slot> slots = slotRepository.findSlotsByTurfIdAndSlotType(turf.getTurfId(), slotType);
            if (slots.isEmpty()) return;

            for (Slot slot : slots) {
                Double basePrice;

                if (newPrice != null && newPrice > 0) {
                    // Owner set custom price → no discount
                    basePrice = newPrice;
                    slot.setBasePrice(newPrice);
                    slot.setDiscountPercent(0.0);
                    slot.setFinalPrice(basePrice);
                } else {
                    // Use turf price per hour + apply discount
                    basePrice = turf.getPricePerHour();
                    slot.setBasePrice(basePrice);
                    Double discount = turf.getDiscount() != null ? turf.getDiscount().doubleValue() : 0.0;
                    slot.setDiscountPercent(discount);
                    slot.setFinalPrice(basePrice * (1 - discount / 100));
                }

                // Sync tournament & advance %
                slot.setTournamentPrice(turf.getTournamentSlotPrice());
                slot.setAdvancePaymentPercentage(turf.getAdvancePaymentPercentage());
            }

            slotRepository.saveAll(slots);
        }
    }

    
