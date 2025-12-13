//package com.turfbook.controller;
//
//import java.time.LocalDate;
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import com.turfbook.dto.SlotDTO;
//import com.turfbook.model.Slot;
//import com.turfbook.repository.SlotRepository;
//
//@RestController
//@RequestMapping("/api")
//@CrossOrigin(origins = "*")
//public class SlotController {
//
//	@Autowired
//    private  SlotRepository slotRepository;
//
//    
//
//    /**
//     * Get all slots for a turf on a specific date
//     */
//    @GetMapping("/slots/{turfId}/{date}")
//    public List<SlotDTO> getSlotsForTurfAndDate(
//            @PathVariable Long turfId,
//            @PathVariable String date) {
//
//        LocalDate slotDate = LocalDate.parse(date);
//
//        List<Slot> slots = slotRepository.findByTurf_TurfIdAndSlotDate(turfId, slotDate);
//
//        return slots.stream()
//                .map(SlotDTO::fromEntity)
//                .toList();
//    }
//}
package com.turfbook.controller;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.turfbook.dto.SlotDTO;
import com.turfbook.dto.UpdateTurfTimingRequestDto;
import com.turfbook.exception.InvalidTimeException;
import com.turfbook.model.Slot;
import com.turfbook.repository.SlotRepository;
import com.turfbook.service.SlotService;

import jakarta.validation.Valid;


//@RestController
//@RequestMapping("/api/slots")
////@CrossOrigin(origins = "*")
//public class SlotController {
//
//    @Autowired
//    private SlotRepository slotRepository;
//    @Autowired
//    SlotService slotService;
//
//
//    @GetMapping("/{turfId}/{slotDate}")  // @GetMapping("/slots/{turfId}/{slotDate}")// shows ths slost status
//    public ResponseEntity<List<SlotDTO>> getSlots(
//            @PathVariable Long turfId,
//            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate slotDate) {
//
//        List<Slot> slots = slotRepository.findByTurf_TurfIdAndSlotDate(turfId, slotDate);
//        List<SlotDTO> slotDTOs = slots.stream().map(SlotDTO::fromEntity).toList();
//        return ResponseEntity.ok(slotDTOs);
//    }
////    @GetMapping("owner/{turfId}/{slotDate}")
////    public ResponseEntity<List<SlotDTO>> getSlotsForOwner(
////            @PathVariable Long turfId,
////            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate slotDate) {
////
////        List<Slot> slots = slotRepository.findByTurf_TurfIdAndSlotDate(turfId, slotDate);
////        if (slots.isEmpty()) {
////            return ResponseEntity.ok(Collections.emptyList());
////        }
////
////        List<SlotDTO> slotDTOs = slots.stream().map(SlotDTO::fromEntity).toList();
////        return ResponseEntity.ok(slotDTOs);
////    }
////    @PutMapping("/{slotId}/status")
////    public ResponseEntity<String> updateSlotStatus(
////            @PathVariable Long slotId,
////            @RequestBody Map<String, Boolean> request) {  // Boolean instead of Integer!
////
////        Boolean isBooked = request.get("isBooked");
////        slotService.updateIsBooked(slotId, isBooked);
////
////        String status = (isBooked ? "Frozen" : "Available");
////        return ResponseEntity.ok("Slot status changed to: " + status);
////    }
//    @PutMapping("/{slotId}/status")
//    public ResponseEntity<String> updateSlotStatus(
//            @PathVariable Long slotId,
//            @RequestBody Map<String, String> request) {
//
//        String newStatus = request.get("status"); // AVAILABLE / UNAVAILABLE
//
//        if (newStatus == null) {
//            return ResponseEntity.badRequest().body("Status is required");
//        }
//
//        Slot slot = slotService.getSlotById(slotId);
//
//        // ❌ Cannot modify booked slots
//        if (slot.getIsBooked() != null && slot.getIsBooked()) {
//            return ResponseEntity.badRequest()
//                    .body("Booked slots cannot be modified");
//        }
//
//        // 🟢 Freeze = UNAVAILABLE → isBooked = null
//        if (newStatus.equals("UNAVAILABLE")) {
//            slot.setIsBooked(null);
//        }
//        // 🟢 Unfreeze = AVAILABLE → isBooked = false
//        else if (newStatus.equals("AVAILABLE")) {
//            slot.setIsBooked(false);
//        }
//        else {
//            return ResponseEntity.badRequest().body("Invalid status value");
//        }
//
//        slotService.saveSlot(slot);
//
//        return ResponseEntity.ok("Slot status updated to: " + newStatus);
//    }
//
//}

@RestController
@RequestMapping("/api/slots")
public class SlotController {

    @Autowired
    private SlotRepository slotRepository;
    
    @Autowired
    private SlotService slotService;

    // ------------------ CUSTOMER VIEW -------------------
    @GetMapping("/{turfId}/{slotDate}")
    public ResponseEntity<List<SlotDTO>> getSlots(
            @PathVariable Long turfId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate slotDate) {

        List<Slot> slots = slotRepository.findByTurf_TurfIdAndSlotDate(turfId, slotDate);
        return ResponseEntity.ok(slots.stream().map(SlotDTO::fromEntity).toList());
    }

    // ------------------ OWNER VIEW ----------------------
    @GetMapping("/owner/{turfId}/{slotDate}")
    public ResponseEntity<List<SlotDTO>> getSlotsForOwner(
            @PathVariable Long turfId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate slotDate) {

        List<Slot> slots = slotRepository.findByTurf_TurfIdAndSlotDate(turfId, slotDate);
        return ResponseEntity.ok(slots.stream().map(SlotDTO::fromEntity).toList());
    }

    // ------------------ UPDATE SLOT STATUS //freeze // unfrezee ----------------------
    @PutMapping("/{slotId}/status")
    public ResponseEntity<String> updateSlotStatus(
            @PathVariable Long slotId,
            @RequestBody Map<String, String> request) {

        String newStatus = request.get("status");

        if (newStatus == null) {
            return ResponseEntity.badRequest().body("Status is required");
        }

        Slot slot = slotService.getSlotById(slotId);

        // ❌ Booked slot cannot be modified
        if (slot.getIsBooked() != null && slot.getIsBooked()) {
            return ResponseEntity.badRequest()
                    .body("Booked slots cannot be modified");
        }

        // ❄ Freeze → isBooked = null
        if (newStatus.equals("UNAVAILABLE")) {
            slot.setIsBooked(null);
        }
        // ✔ Unfreeze → isBooked = false
        else if (newStatus.equals("AVAILABLE")) {
            slot.setIsBooked(false);
        }
        else {
            return ResponseEntity.badRequest().body("Invalid status value");
        }

        slotService.saveSlot(slot);
        return ResponseEntity.ok("Slot status updated to: " + newStatus);
    }
    ///-----owner slot update
//    @PutMapping("/owner/update-slot-timing")
//    public ResponseEntity<String> updateTurfSlotTiming(
//            @Valid @RequestBody UpdateTurfTimingRequestDto request) {
//
//        slotService.updateTurfSlotTiming(request);
//
//        return ResponseEntity.ok("Turf slot timing updated and missing future slots regenerated successfully.");
//    }
    @PutMapping("/owner/update-slot-timing")
    public ResponseEntity<String> updateTurfSlotTiming(
            @Valid @RequestBody UpdateTurfTimingRequestDto request) {
        try {
            slotService.updateTurfSlotTiming(request);
            return ResponseEntity.ok("Turf slot timing updated successfully.");
        } catch (InvalidTimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage()); // show exact conflict
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Unexpected error: " + ex.getMessage());
        }
    }

}

