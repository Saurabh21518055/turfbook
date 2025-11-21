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
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.turfbook.dto.SlotDTO;
import com.turfbook.model.Slot;
import com.turfbook.repository.SlotRepository;

//@RestController
//@RequestMapping("/api/slots")
//@CrossOrigin(origins = "*")
//public class SlotController {
//
//    @Autowired
//    private SlotRepository slotRepository;
//
//    @GetMapping("/{turfId}/{date}")
//    public List<SlotDTO> getSlotsForTurfAndDate(
//            @PathVariable Long turfId,
//            @PathVariable String date) {
//
//        LocalDate slotDate = LocalDate.parse(date);
//        List<Slot> slots = slotRepository.findByTurf_TurfIdAndSlotDate(turfId, slotDate);
//
//        return slots.stream()
//                .map(SlotDTO::fromEntity)
//                .toList();
//    }
//
@RestController
@RequestMapping("/api/slots")
@CrossOrigin(origins = "*")
public class SlotController {

    @Autowired
    private SlotRepository slotRepository;

//    @GetMapping("/{turfId}/{date}")
//    public List<SlotDTO> getSlotsForTurfAndDate(
//            @PathVariable Long turfId,
//            @PathVariable String date) {
//
//        LocalDate slotDate = LocalDate.parse(date);
//        List<Slot> slots = slotRepository.findByTurf_TurfIdAndSlotDate(turfId, slotDate);
//
//        return slots.stream()
//                .map(SlotDTO::fromEntity)
//                .toList();
//    }
    @GetMapping("/slots/{turfId}/{slotDate}")
    public ResponseEntity<List<SlotDTO>> getSlots(
            @PathVariable Long turfId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate slotDate) {

        List<Slot> slots = slotRepository.findByTurf_TurfIdAndSlotDate(turfId, slotDate);
        List<SlotDTO> slotDTOs = slots.stream().map(SlotDTO::fromEntity).toList();
        return ResponseEntity.ok(slotDTOs);
    }
}

//}
