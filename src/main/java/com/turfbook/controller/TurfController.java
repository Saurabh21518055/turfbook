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

        // Suppose you want prices for a particular date, e.g., today or a fixed date.
        LocalDate slotDate = LocalDate.now(); // or any date you want

        // Fetch prices by slot type
        dto.setMorningPrice(fetchSlotPrice(turfId, "Morning", slotDate));
        dto.setAfternoonPrice(fetchSlotPrice(turfId, "Afternoon", slotDate));
        dto.setEveningPrice(fetchSlotPrice(turfId, "Evening", slotDate));
        dto.setNightPrice(fetchSlotPrice(turfId, "Night", slotDate));

        return ResponseEntity.ok(dto);
    }

    private Double fetchSlotPrice(Long turfId, String slotType, LocalDate slotDate) {
        List<Slot> slots = slotRepository.findSlotsByTurfIdAndTypeAndDate(turfId, slotType, slotDate);
        if (slots.isEmpty()) return null;
        // Assuming the first slot’s finalPrice as the price for that slot type
        return slots.get(0).getFinalPrice();
    }


    
    @PutMapping("update-turf/{turfId}")
    public ResponseEntity<String> updateTurf(@PathVariable Long turfId,
                                             @RequestBody EditTurfRequestDto dto) {

        // Fetch turf
        Turf turf = turfRepository.findById(turfId)
                .orElseThrow(() -> new RuntimeException("Turf not found"));

        // Update turf fields
        turf.setTurfName(dto.getTurfName());
        turf.setTurfSize(dto.getTurfSize());
        turf.setLocationUrl(dto.getLocationUrl());
        turf.setPricePerHour(dto.getPricePerHour());
        turf.setDiscount(dto.getDiscount() != null ? dto.getDiscount().floatValue() : null);
        turf.setAdvancePaymentPercentage(dto.getAdvancePaymentPercentage() != null ? dto.getAdvancePaymentPercentage().doubleValue() : null);
        turf.setTournamentSlotPrice(dto.getTournamentPrice());

        turfRepository.save(turf);

        // Update slots by type
        updateSlotPrice(turfId, "Morning", dto.getMorningPrice());
        updateSlotPrice(turfId, "Afternoon", dto.getAfternoonPrice());
        updateSlotPrice(turfId, "Evening", dto.getEveningPrice());
        updateSlotPrice(turfId, "Night", dto.getNightPrice());

        return ResponseEntity.ok("Turf and slot prices updated successfully");
    }

//    private void updateSlotPrice(Long turfId, String slotType, Double newPrice) {/// aply discount also
//        if (newPrice == null) return;
//
//        List<Slot> slots = slotRepository.findSlotsByTurfIdAndSlotType(turfId, slotType);
//
//        if (slots.isEmpty()) return;
//
//        for (Slot slot : slots) {
//            slot.setBasePrice(newPrice);
//            if (slot.getTurf().getDiscount() != null) {
//                slot.setFinalPrice(newPrice * (1 - slot.getTurf().getDiscount() / 100));
//            } else {
//                slot.setFinalPrice(newPrice);
//            }
//        }
//
//        slotRepository.saveAll(slots);
//    }

    private void updateSlotPrice(Long turfId, String slotType, Double newPrice) {
        if (newPrice == null) return;

        List<Slot> slots = slotRepository.findSlotsByTurfIdAndSlotType(turfId, slotType);

        if (slots.isEmpty()) return;

        for (Slot slot : slots) {
            slot.setBasePrice(newPrice);
            slot.setFinalPrice(newPrice); // just set final price same as base price
        }

        slotRepository.saveAll(slots);
    }




}
