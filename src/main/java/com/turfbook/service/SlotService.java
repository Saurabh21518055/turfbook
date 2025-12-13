package com.turfbook.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turfbook.dto.UpdateTurfTimingRequestDto;
import com.turfbook.exception.InvalidTimeException;
import com.turfbook.exception.TurfNotFoundException;
import com.turfbook.model.Slot;
import com.turfbook.model.Turf;
import com.turfbook.repository.SlotRepository;
import com.turfbook.repository.TurfRepository;

import jakarta.transaction.Transactional;

@Service
public class SlotService {
	@Autowired 
	SlotRepository slotRepository;
	  @Autowired private TurfRepository turfRepository;
	public Slot getSlotById(Long slotId) {
	    return slotRepository.findById(slotId)
	            .orElseThrow(() -> new RuntimeException("Slot not found"));
	}

	public Slot saveSlot(Slot slot) {
	    return slotRepository.save(slot);
	}

	private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

//    @Transactional
//    public void updateTurfSlotTiming(UpdateTurfTimingRequestDto request) {//no update posiible
//
//        // 1️⃣ Find turf
//        Turf turf = turfRepository.findById(request.getTurfId())
//                .orElseThrow(() -> new TurfNotFoundException("Turf not found with ID: " + request.getTurfId()));
//
//        // 2️⃣ Parse time
//        LocalTime newStart = LocalTime.parse(request.getStartTime(), formatter);
//        LocalTime newEnd = LocalTime.parse(request.getEndTime(), formatter);
//     // 3️⃣ Fetch future slots including today
//        LocalDate today = LocalDate.now();
//        List<Slot> futureSlots = slotRepository.findByTurfAndSlotDateAfter(turf, today.minusDays(1));
//
//        // 4️⃣ Check: booked slots must not be outside new timing
//        for (Slot slot : futureSlots) {
//            if (slot.getIsBooked() && isSlotOutsideNewTiming(slot, newStart, newEnd)) {
//                throw new InvalidTimeException(
//                        "Cannot update timing. A booked slot exists outside new time range: " +
//                                slot.getSlotDate() + " " + slot.getStartTime() + "-" + slot.getEndTime()
//                );
//            }
//        }
//     // 5️⃣ Delete unbooked invalid slots
//        for (Slot slot : futureSlots) {
//            if (!slot.getIsBooked() && isSlotOutsideNewTiming(slot, newStart, newEnd)) {
//                slotRepository.delete(slot);
//            }
//        }
//
//        // 6️⃣ Update turf open/close time
//        turf.setOpenTime(newStart);
//        turf.setCloseTime(newEnd);
//        turfRepository.save(turf);
//
//        // 7️⃣ Generate missing slots (for next 30 days)
//        generateMissingSlots(turf, today, 30);
//    }
//    /**
//     * TRUE if slot is outside updated timing
//     */
//    private boolean isSlotOutsideNewTiming(Slot slot, LocalTime newStart, LocalTime newEnd) {
//
//        LocalTime s = slot.getStartTime();
//        LocalTime e = slot.getEndTime();
//
//        if (!newEnd.isBefore(newStart)) {
//            // Normal timing (e.g., 06:00–22:00)
//            return s.isBefore(newStart) || e.isAfter(newEnd);
//        } else {
//            // Cross-midnight (e.g., 22:00–06:00)
//            int sm = s.toSecondOfDay() / 60;
//            int em = e.toSecondOfDay() / 60;
//            int nsm = newStart.toSecondOfDay() / 60;
//            int nem = newEnd.toSecondOfDay() / 60;
//            if (em <= sm) em += 1440;
//            if (nem <= nsm) nem += 1440;
//
//            return sm < nsm || em > nem;
//        }
//    }
//	
	//------------------------------------- hiiii----------
//	@Transactional
//	public void updateTurfSlotTiming(UpdateTurfTimingRequestDto request) {//it changes slot if not bookedd and  keep booking slpt
//
//	    Turf turf = turfRepository.findById(request.getTurfId())
//	            .orElseThrow(() -> new TurfNotFoundException("Turf not found with ID: " + request.getTurfId()));
//
//	    LocalTime newStart = LocalTime.parse(request.getStartTime(), formatter);
//	    LocalTime newEnd = LocalTime.parse(request.getEndTime(), formatter);
//
//	    LocalDate today = LocalDate.now();
//
//	    // Fetch all future slots (including today)
//	    List<Slot> futureSlots = slotRepository.findByTurfAndSlotDateAfter(turf, today.minusDays(1));
//
//	    // Sort by date ascending
//	    futureSlots.sort(Comparator.comparing(Slot::getSlotDate));
//
//	    // Track the earliest date where booked slot is outside new timing
//	    LocalDate earliestConflictDate = null;
//
//	    for (Slot slot : futureSlots) {
//	        if (slot.getIsBooked() && isSlotOutsideNewTiming(slot, newStart, newEnd)) {
//	            if (earliestConflictDate == null || slot.getSlotDate().isBefore(earliestConflictDate)) {
//	                earliestConflictDate = slot.getSlotDate();
//	            }
//	        }
//	    }
//
//	    // If there is a conflict, cannot update slots on or after that day for reducing
//	    LocalDate updateFromDate = today;
//	    if (earliestConflictDate != null) {
//	        if (newEnd.isBefore(turf.getCloseTime()) || newStart.isAfter(turf.getOpenTime())) {
//	            // Reducing timing, block update from conflict date onwards
//	            updateFromDate = earliestConflictDate.plusDays(1);
//	        }
//	    }
//
//	    // Delete unbooked slots outside new range starting from updateFromDate
//	    for (Slot slot : futureSlots) {
//	        if (!slot.getIsBooked() && !slot.getSlotDate().isBefore(updateFromDate) && isSlotOutsideNewTiming(slot, newStart, newEnd)) {
//	            slotRepository.delete(slot);
//	        }
//	    }
//
//	    // Update turf open/close times
//	    turf.setOpenTime(newStart);
//	    turf.setCloseTime(newEnd);
//	    turfRepository.save(turf);
//
//	    // Generate missing slots starting from today (new slots will be added without duplicating)
//	    generateMissingSlots(turf, today, 30);
//	}
//
//	private boolean isSlotOutsideNewTiming(Slot slot, LocalTime newStart, LocalTime newEnd) {
//	    LocalTime s = slot.getStartTime();
//	    LocalTime e = slot.getEndTime();
//
//	    if (!newEnd.isBefore(newStart)) { // Normal timing (e.g., 06:00–22:00)
//	        return s.isBefore(newStart) || e.isAfter(newEnd);
//	    } else { // Cross-midnight (e.g., 22:00–06:00)
//	        int sm = s.toSecondOfDay() / 60;
//	        int em = e.toSecondOfDay() / 60;
//	        int nsm = newStart.toSecondOfDay() / 60;
//	        int nem = newEnd.toSecondOfDay() / 60;
//	        if (em <= sm) em += 1440;
//	        if (nem <= nsm) nem += 1440;
//	        return sm < nsm || em > nem;
//	    }
//	}

	//-------------------------------- noooo use for now ------------
//	@Transactional
//	public void updateTurfSlotTiming(UpdateTurfTimingRequestDto request) {
//
//	    Turf turf = turfRepository.findById(request.getTurfId())
//	            .orElseThrow(() -> new TurfNotFoundException("Turf not found with ID: " + request.getTurfId()));
//
//	    LocalTime newStart = LocalTime.parse(request.getStartTime(), formatter);
//	    LocalTime newEnd = LocalTime.parse(request.getEndTime(), formatter);
//
//	    LocalDate today = LocalDate.now();
//
//	    // Fetch all future slots (including today)
//	    List<Slot> futureSlots = slotRepository.findByTurfAndSlotDateAfter(turf, today.minusDays(1));
//
//	    // Sort by date ascending
//	    futureSlots.sort(Comparator.comparing(Slot::getSlotDate));
//
//	    // 1️⃣ Find all dates with booked slots outside new timing
//	    Set<LocalDate> conflictDates = new HashSet<>();
//	    for (Slot slot : futureSlots) {
//	        if (slot.getIsBooked() && isSlotOutsideNewTiming(slot, newStart, newEnd)) {
//	            conflictDates.add(slot.getSlotDate());
//	        }
//	    }
//
//	    // 2️⃣ Determine earliest date where update is allowed
//	    LocalDate lastConflictDate = conflictDates.isEmpty() ? null :
//	            conflictDates.stream().max(LocalDate::compareTo).get(); // last booked day outside new timing
//
//	    LocalDate updateFromDate = (lastConflictDate == null) ? today : lastConflictDate.plusDays(1);
//
//	    // 3️⃣ Delete unbooked invalid slots starting from updateFromDate
//	    for (Slot slot : futureSlots) {
//	        if (!slot.getIsBooked() && !slot.getSlotDate().isBefore(updateFromDate) && isSlotOutsideNewTiming(slot, newStart, newEnd)) {
//	            slotRepository.delete(slot);
//	        }
//	    }
//
//	    // 4️⃣ Update turf open/close times
//	    turf.setOpenTime(newStart);
//	    turf.setCloseTime(newEnd);
//	    turfRepository.save(turf);
//
//	    // 5️⃣ Generate missing slots starting from updateFromDate
//	    int remainingDays = (int) ChronoUnit.DAYS.between(updateFromDate, today.plusDays(30));
//	    generateMissingSlots(turf, updateFromDate, remainingDays);
//	}
//
//	private boolean isSlotOutsideNewTiming(Slot slot, LocalTime newStart, LocalTime newEnd) {
//	    LocalTime s = slot.getStartTime();
//	    LocalTime e = slot.getEndTime();
//
//	    if (!newEnd.isBefore(newStart)) { // Normal timing (e.g., 06:00–22:00)
//	        return s.isBefore(newStart) || e.isAfter(newEnd);
//	    } else { // Cross-midnight
//	        int sm = s.toSecondOfDay() / 60;
//	        int em = e.toSecondOfDay() / 60;
//	        int nsm = newStart.toSecondOfDay() / 60;
//	        int nem = newEnd.toSecondOfDay() / 60;
//	        if (em <= sm) em += 1440;
//	        if (nem <= nsm) nem += 1440;
//	        return sm < nsm || em > nem;
//	    }
//	}


	/**
     * Generates only missing slots between newStart → newEnd.
     * Does NOT delete booked slots.
     */
//    private void generateMissingSlots(Turf turf, LocalDate startDate, int days) {
//
//        LocalTime start = turf.getOpenTime();
//        LocalTime end = turf.getCloseTime();
//
//        double base = turf.getPricePerHour();
//        double discount = turf.getDiscount() == null ? 0.0 : turf.getDiscount();
//        double tournament = turf.getTournamentSlotPrice();
//        double advance = turf.getAdvancePaymentPercentage();
//
//        for (int d = 0; d < days; d++) {
//
//            LocalDate date = startDate.plusDays(d);
//            LocalTime current = start;
//
//            while (true) {
//            	// Handle cross-midnight next time
//                LocalTime next = current.plusHours(1);
//                if (next.equals(LocalTime.MIDNIGHT)) next = LocalTime.of(0, 0);
//
//                // Stop if reached end (normal or cross-midnight)
//                if (!end.isBefore(start)) { 
//                    if (!current.isBefore(end)) break;
//                } else { 
//                    // cross-midnight scenario
//                    if (current.equals(end)) break;
//                }
//
//                // Check if slot already exists
//                boolean exists = slotRepository.existsByTurfAndSlotDateAndStartTime(turf, date, current);
//                if (!exists) {
//                    Slot slot = new Slot();
//                    slot.setTurf(turf);
//                    slot.setSlotDate(date);
//                    slot.setStartTime(current);
//                    slot.setEndTime(next);
//                    slot.setSlotType(getSlotType(current));
//                    slot.setBasePrice(base);
//                    slot.setDiscountPercent(discount);
//                    slot.setFinalPrice(base - (base * discount / 100));
//                    slot.setTournamentPrice(tournament);
//                    slot.setAdvancePaymentPercentage(advance);
//                    slot.setIsBooked(false);
//
//                    slotRepository.save(slot);
//                }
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
//	
	
	//-------------------usable
//	@Transactional
//	public void updateTurfSlotTiming(UpdateTurfTimingRequestDto request) {
//	    Turf turf = turfRepository.findById(request.getTurfId())
//	            .orElseThrow(() -> new TurfNotFoundException("Turf not found with ID: " + request.getTurfId()));
//
//	    LocalTime newStart = LocalTime.parse(request.getStartTime(), formatter);
//	    LocalTime newEnd = LocalTime.parse(request.getEndTime(), formatter);
//	    LocalDate today = LocalDate.now();
//
//	    // Fetch all future slots (including today)
//	    List<Slot> futureSlots = slotRepository.findByTurfAndSlotDateAfter(turf, today.minusDays(1));
//	    futureSlots.sort(Comparator.comparing(Slot::getSlotDate));
//
//	    // 1️⃣ Find earliest conflict date where booked slot is outside new timing
//	    LocalDate earliestConflictDate = null;
//	    for (Slot slot : futureSlots) {
//	        if (slot.getIsBooked() && isSlotOutsideNewTiming(slot, newStart, newEnd)) {
//	            if (earliestConflictDate == null || slot.getSlotDate().isBefore(earliestConflictDate)) {
//	                earliestConflictDate = slot.getSlotDate();
//	            }
//	        }
//	    }
//
//	    // 2️⃣ Determine update starting date
//	    LocalDate updateFromDate = today;
//	    if (earliestConflictDate != null) {
//	        // If reducing hours, prevent updating slots on or after the conflict
//	        if (newEnd.isBefore(turf.getCloseTime()) || newStart.isAfter(turf.getOpenTime())) {
//	            updateFromDate = earliestConflictDate.plusDays(1);
//	        }
//	    }
//
//	    // 3️⃣ Delete unbooked slots outside new timing starting from updateFromDate
//	    for (Slot slot : futureSlots) {
//	        if (!slot.getIsBooked() && !slot.getSlotDate().isBefore(updateFromDate)
//	                && isSlotOutsideNewTiming(slot, newStart, newEnd)) {
//	            slotRepository.delete(slot);
//	        }
//	    }
//
//	    // 4️⃣ Update turf open/close times
//	    turf.setOpenTime(newStart);
//	    turf.setCloseTime(newEnd);
//	    turfRepository.save(turf);
//
//	    // 5️⃣ Generate missing slots with dynamic pricing and types
//	    int remainingDays = 30; // or calculate dynamically
//	    generateOrUpdateSlots(turf, updateFromDate, remainingDays);
//	}
//
//	// Determines if a slot is outside new turf timing (supports cross-midnight)
//	private boolean isSlotOutsideNewTiming(Slot slot, LocalTime newStart, LocalTime newEnd) {
//	    LocalTime s = slot.getStartTime();
//	    LocalTime e = slot.getEndTime();
//
//	    if (!newEnd.isBefore(newStart)) { // normal timing
//	        return s.isBefore(newStart) || e.isAfter(newEnd);
//	    } else { // cross-midnight
//	        int sm = s.toSecondOfDay() / 60;
//	        int em = e.toSecondOfDay() / 60;
//	        int nsm = newStart.toSecondOfDay() / 60;
//	        int nem = newEnd.toSecondOfDay() / 60;
//	        if (em <= sm) em += 1440;
//	        if (nem <= nsm) nem += 1440;
//	        return sm < nsm || em > nem;
//	    }
//	}
//
//	// Generate or update slots dynamically with pricing
//	@Transactional
//	public void generateOrUpdateSlots(Turf turf, LocalDate startDate, int days) {
//	    LocalTime start = turf.getOpenTime();
//	    LocalTime end = turf.getCloseTime();
//	    double base = turf.getPricePerHour();
//	    double discount = turf.getDiscount() == null ? 0.0 : turf.getDiscount();
//	    double tournament = turf.getTournamentSlotPrice();
//	    double advance = turf.getAdvancePaymentPercentage();
//	    boolean isCrossMidnight = end.isBefore(start);
//
//	    for (int d = 0; d < days; d++) {
//	        LocalDate date = startDate.plusDays(d);
//	        LocalTime current = start;
//
//	        while (true) {
//	            LocalTime next = current.plusHours(1);
//	            if (next.equals(LocalTime.MIDNIGHT)) next = LocalTime.of(0, 0);
//
//	            LocalDate slotDate = (isCrossMidnight && current.isBefore(start)) ? date.plusDays(1) : date;
//
//	            if (!isCrossMidnight && !current.isBefore(end)) break;
//	            if (isCrossMidnight && current.equals(end)) break;
//
//	            Slot slot = slotRepository.findByTurfAndSlotDateAndStartTime(turf, slotDate, current)
//	                    .orElseGet(Slot::new);
//
//	            slot.setTurf(turf);
//	            slot.setSlotDate(slotDate);
//	            slot.setStartTime(current);
//	            slot.setEndTime(next);
//
//	            String slotType = getSlotType(current);
//	            slot.setSlotType(slotType);
//
//	            slot.setBasePrice(base);
//	            slot.setDiscountPercent(discount);
//	            slot.setFinalPrice(Math.round(calculateSlotPrice(slotType, base, discount) * 100.0) / 100.0);
//	            slot.setTournamentPrice(tournament);
//	            slot.setAdvancePaymentPercentage(advance);
//	            slot.setIsBooked(slot.getIsBooked() != null && slot.getIsBooked());
//
//	            slotRepository.save(slot);
//	            current = next;
//	        }
//	    }
//	}
//
//	// Determine slot type based on start time
////	private String getSlotType(LocalTime time) {
////	    if (time.isBefore(LocalTime.of(4, 0))) return "Night";        // 12 AM - 4 AM
////	    if (!time.isBefore(LocalTime.of(4, 0)) && time.isBefore(LocalTime.NOON)) return "Morning"; // 4 AM - 12 PM
////	    if (!time.isBefore(LocalTime.NOON) && time.isBefore(LocalTime.of(17, 0))) return "Afternoon"; // 12 PM - 5 PM
////	    if (!time.isBefore(LocalTime.of(17, 0)) && time.isBefore(LocalTime.of(20, 0))) return "Evening"; // 5 PM - 8 PM
////	    return "Night"; // 8 PM - 12 AM
////	}
//	 // Determine slot type based on start time and your specific time slots:
//
////-------------------------	
////    private String getSlotType(LocalTime time) {
////        if (time.isBefore(LocalTime.of(4, 0))) return "Night";                 // 00:00 - 03:59
////        if (!time.isBefore(LocalTime.of(4, 0)) && time.isBefore(LocalTime.NOON)) return "Morning"; // 04:00 - 11:59
////        if (!time.isBefore(LocalTime.NOON) && time.isBefore(LocalTime.of(16, 0))) return "Afternoon"; // 12:00 - 15:59
////        if (!time.isBefore(LocalTime.of(16, 0)) && time.isBefore(LocalTime.of(20, 0))) return "Evening"; // 16:00 - 19:59
////        return "Night"; // 20:00 - 23:59
////    }
//	private String getSlotType(LocalTime time) {
//
//	    // Overnight: 00:00 - 03:59
//	    if (time.isBefore(LocalTime.of(4, 0)))
//	        return "Overnight";
//
//	    // Morning: 04:00 - 11:59
//	    if (!time.isBefore(LocalTime.of(4, 0)) && time.isBefore(LocalTime.NOON))
//	        return "Morning";
//
//	    // Afternoon: 12:00 - 15:59
//	    if (!time.isBefore(LocalTime.NOON) && time.isBefore(LocalTime.of(16, 0)))
//	        return "Afternoon";
//
//	    // Evening: 16:00 - 19:59
//	    if (!time.isBefore(LocalTime.of(16, 0)) && time.isBefore(LocalTime.of(20, 0)))
//	        return "Evening";
//
//	    // Night: 20:00 - 23:59
//	    return "Night";
//	}
//
//	
//	//-----------
//
//
//
////	// Calculate slot price dynamically based on type
////	private double calculateSlotPrice(String slotType, double base, double discount) {
////	    double multiplier = switch (slotType) {
////	        case "Morning" -> 1.0;
////	        case "Afternoon" -> 1.1;
////	        case "Evening" -> 1.2;
////	        case "Night" -> 1.3;
////	        default -> 1.0;
////	    };
////	    double price = base * multiplier;
////	    return price - (price * discount / 100);
////	}
//	// Calculate slot price dynamically based on type
//	private double calculateSlotPrice(String slotType, double base, double discount) {
//	    double multiplier = switch (slotType) {
//	        case "Overnight" -> 1.0;   // 12 AM - 4 AM
//	        case "Morning" -> 1.0;      // 4 AM - 11:59 AM
//	        case "Afternoon" -> 1.0;    // 12 PM - 3:59 PM
//	        case "Evening" -> 1.0;      // 4 PM - 7:59 PM
//	        case "Night" -> 1.0;        // 8 PM - 11:59 PM
//	        default -> 1.0;
//	    };
//	    double price = base * multiplier;
//	    return price - (price * discount / 100);
//	}
//
//	
//	//------------above usable--
//	
//	@Transactional
//	public void updateTurfSlotTiming(UpdateTurfTimingRequestDto request) {
//	    Turf turf = turfRepository.findById(request.getTurfId())
//	            .orElseThrow(() -> new TurfNotFoundException("Turf not found with ID: " + request.getTurfId()));
//
//	    LocalTime newStart = LocalTime.parse(request.getStartTime(), formatter);
//	    LocalTime newEnd = LocalTime.parse(request.getEndTime(), formatter);
//	    LocalDate today = LocalDate.now();
//
//	    // Fetch all future slots (including today)
//	    List<Slot> futureSlots = slotRepository.findByTurfAndSlotDateAfter(turf, today.minusDays(1));
//	    futureSlots.sort(Comparator.comparing(Slot::getSlotDate));
//
//	    // 1️⃣ Find earliest conflict date where booked slot is outside new timing
//	    LocalDate earliestConflictDate = null;
//	    for (Slot slot : futureSlots) {
//	        if (slot.getIsBooked() && isSlotOutsideNewTiming(slot, newStart, newEnd)) {
//	            if (earliestConflictDate == null || slot.getSlotDate().isBefore(earliestConflictDate)) {
//	                earliestConflictDate = slot.getSlotDate();
//	            }
//	        }
//	    }
//
//	    // 2️⃣ Determine update starting date
//	    LocalDate updateFromDate = today;
//	    if (earliestConflictDate != null) {
//	        // If reducing hours, prevent updating slots on or after the conflict
//	        if (newEnd.isBefore(turf.getCloseTime()) || newStart.isAfter(turf.getOpenTime())) {
//	            updateFromDate = earliestConflictDate.plusDays(1);
//	        }
//	    }
//
//	    // 3️⃣ Delete unbooked slots outside new timing starting from updateFromDate
//	    for (Slot slot : futureSlots) {
//	        if (!slot.getIsBooked() &&
//	            !slot.getSlotDate().isBefore(updateFromDate) &&
//	            isSlotOutsideNewTiming(slot, newStart, newEnd)) {
//
//	            slotRepository.delete(slot);
//	        }
//	    }
//
//	    // 4️⃣ Update turf open/close times
//	    turf.setOpenTime(newStart);
//	    turf.setCloseTime(newEnd);
//	    turfRepository.save(turf);
//
//	    // 5️⃣ Generate missing slots with dynamic pricing and types
//	    int remainingDays = 30; // or calculate dynamically
//	    generateOrUpdateSlots(turf, updateFromDate, remainingDays);
//	}
//
//
//	// Determines if a slot is outside new turf timing (supports cross-midnight + 24 hrs)
//	private boolean isSlotOutsideNewTiming(Slot slot, LocalTime newStart, LocalTime newEnd) {
//
//	    // ⭐ FIX: 24 HOURS = no slot is outside
//	    if (newStart.equals(newEnd)) return false;
//
//	    LocalTime s = slot.getStartTime();
//	    LocalTime e = slot.getEndTime();
//
//	    if (!newEnd.isBefore(newStart)) { // normal timing
//	        return s.isBefore(newStart) || e.isAfter(newEnd);
//	    } else { // cross-midnight
//	        int sm = s.toSecondOfDay() / 60;
//	        int em = e.toSecondOfDay() / 60;
//	        int nsm = newStart.toSecondOfDay() / 60;
//	        int nem = newEnd.toSecondOfDay() / 60;
//	        if (em <= sm) em += 1440;
//	        if (nem <= nsm) nem += 1440;
//	        return sm < nsm || em > nem;
//	    }
//	}
//
//
//	// Generate or update slots dynamically with pricing
//	@Transactional
//	public void generateOrUpdateSlots(Turf turf, LocalDate startDate, int days) {
//
//	    LocalTime start = turf.getOpenTime();
//	    LocalTime end = turf.getCloseTime();
//	    double base = turf.getPricePerHour();
//	    double discount = turf.getDiscount() == null ? 0.0 : turf.getDiscount();
//	    double tournament = turf.getTournamentSlotPrice();
//	    double advance = turf.getAdvancePaymentPercentage();
//	    boolean isCrossMidnight = end.isBefore(start);
//	    boolean isFullDay = start.equals(end);
//
//	    for (int d = 0; d < days; d++) {
//	        LocalDate date = startDate.plusDays(d);
//	        LocalTime current = start;
//	        boolean firstLoop = true;
//
//	        while (true) {
//
//	            LocalTime next = current.plusHours(1);
//	            if (next.equals(LocalTime.MIDNIGHT)) next = LocalTime.of(0, 0);
//
//	            LocalDate slotDate = (isCrossMidnight && current.isBefore(start)) ? date.plusDays(1) : date;
//
//	            // ⭐ FIX: 24 HOURS → allow full circular loop
//	            if (isFullDay) {
//	                if (!firstLoop && current.equals(start)) break;
//	            }
//	            // normal cases
//	            else if (!isCrossMidnight && !current.isBefore(end)) break;
//	            else if (isCrossMidnight && current.equals(end)) break;
//
//	            firstLoop = false;
//
//	            Slot slot = slotRepository
//	                    .findByTurfAndSlotDateAndStartTime(turf, slotDate, current)
//	                    .orElseGet(Slot::new);
//
//	            slot.setTurf(turf);
//	            slot.setSlotDate(slotDate);
//	            slot.setStartTime(current);
//	            slot.setEndTime(next);
//
//	            String slotType = getSlotType(current);
//	            slot.setSlotType(slotType);
//
//	            slot.setBasePrice(base);
//	            slot.setDiscountPercent(discount);
//	            slot.setFinalPrice(Math.round(calculateSlotPrice(slotType, base, discount) * 100.0) / 100.0);
//	            slot.setTournamentPrice(tournament);
//	            slot.setAdvancePaymentPercentage(advance);
//	            slot.setIsBooked(slot.getIsBooked() != null && slot.getIsBooked());
//
//	            slotRepository.save(slot);
//
//	            current = next;
//	        }
//	    }
//	}
//
//
//	// Determine slot type
//	private String getSlotType(LocalTime time) {
//	    if (time.isBefore(LocalTime.of(4, 0))) return "Overnight";
//	    if (time.isBefore(LocalTime.NOON)) return "Morning";
//	    if (time.isBefore(LocalTime.of(16, 0))) return "Afternoon";
//	    if (time.isBefore(LocalTime.of(20, 0))) return "Evening";
//	    return "Night";
//	}
//
//
//	// Price logic
//	private double calculateSlotPrice(String slotType, double base, double discount) {
//	    double multiplier = 1.0;
//	    double price = base * multiplier;
//	    return price - (price * discount / 100);
//	}
//
//	
	
	@Transactional
	public void updateTurfSlotTiming(UpdateTurfTimingRequestDto request) {
	    Turf turf = turfRepository.findById(request.getTurfId())
	            .orElseThrow(() -> new TurfNotFoundException("Turf not found with ID: " + request.getTurfId()));

	    LocalTime newStart = LocalTime.parse(request.getStartTime(), formatter);
	    LocalTime newEnd = LocalTime.parse(request.getEndTime(), formatter);
	    LocalDate today = LocalDate.now();

	    // Fetch all future slots
	    List<Slot> futureSlots = slotRepository.findByTurfAndSlotDateAfter(turf, today.minusDays(1));
	    futureSlots.sort(Comparator.comparing(Slot::getSlotDate));

	    // Find earliest conflict date (booked slot outside new timing)
	    LocalDate earliestConflictDate = null;
	    for (Slot slot : futureSlots) {
	        if (slot.getIsBooked() && isSlotOutsideNewTiming(slot, newStart, newEnd)) {
	            if (earliestConflictDate == null || slot.getSlotDate().isBefore(earliestConflictDate)) {
	                earliestConflictDate = slot.getSlotDate();
	            }
	        }
	    }

	    LocalDate updateFromDate = today;
	    if (earliestConflictDate != null) {
	        if (newEnd.isBefore(turf.getCloseTime()) || newStart.isAfter(turf.getOpenTime())) {
	            updateFromDate = earliestConflictDate.plusDays(1);
	        }
	    }

	    // Delete unbooked slots outside new timing starting from updateFromDate
	    for (Slot slot : futureSlots) {
	        if (!slot.getIsBooked() &&
	            !slot.getSlotDate().isBefore(updateFromDate) &&
	            isSlotOutsideNewTiming(slot, newStart, newEnd)) {
	            slotRepository.delete(slot);
	        }
	    }

	    // Update turf open/close
	    turf.setOpenTime(newStart);
	    turf.setCloseTime(newEnd);
	    turfRepository.save(turf);

	    // Generate/update dynamic slots
	    generateOrUpdateSlots(turf, updateFromDate, 30); // next 30 days
	}

	private boolean isSlotOutsideNewTiming(Slot slot, LocalTime newStart, LocalTime newEnd) {
	    // Full 24 hours means no slots are outside
	    if (newStart.equals(newEnd)) return false;

	    LocalTime slotStart = slot.getStartTime();
	    LocalTime slotEnd = slot.getEndTime();

	    // Normalize slotEnd for cross-midnight (e.g., 23:00 - 00:00 means slotEnd = 00:00 next day)
	    if (slotEnd.equals(LocalTime.MIDNIGHT)) {
	        slotEnd = LocalTime.of(23, 59, 59); // Treat midnight as end of the day for easier comparison
	    }

	    if (!newEnd.isBefore(newStart)) {
	        // Normal timing window (e.g., 06:00 - 20:00)
	        return slotStart.isBefore(newStart) || slotEnd.isAfter(newEnd);
	    } else {
	        // Cross-midnight timing window (e.g., 20:00 - 06:00)
	        boolean startsAfterNewStart = !slotStart.isBefore(newStart); // slotStart >= newStart
	        boolean endsBeforeNewEnd = slotEnd.isBefore(newEnd) || slotEnd.equals(newEnd);

	        // Slot is inside if it starts after or at newStart OR ends before or at newEnd
	        return !(startsAfterNewStart || endsBeforeNewEnd);
	    }
	}


	@Transactional
	public void generateOrUpdateSlots(Turf turf, LocalDate startDate, int days) {
	    LocalTime start = turf.getOpenTime();
	    LocalTime end = turf.getCloseTime();
	    boolean isCrossMidnight = end.isBefore(start);
	    boolean isFullDay = start.equals(end);

	    double base = turf.getPricePerHour();
	    double discount = turf.getDiscount() == null ? 0.0 : turf.getDiscount();
	    double tournament = turf.getTournamentSlotPrice();
	    double advance = turf.getAdvancePaymentPercentage();

	    for (int d = 0; d < days; d++) {
	        LocalDate date = startDate.plusDays(d);
	        LocalTime current = start;
	        boolean firstLoop = true;

	        while (true) {
	            LocalTime next = current.plusHours(1);
	            if (next.equals(LocalTime.MIDNIGHT)) next = LocalTime.of(0, 0);

	            LocalDate slotDate = (isCrossMidnight && current.isBefore(start)) ? date.plusDays(1) : date;

	            // Stop conditions
	            if (isFullDay) { if (!firstLoop && current.equals(start)) break; }
	            else if (!isCrossMidnight && !current.isBefore(end)) break;
	            else if (isCrossMidnight && current.equals(end)) break;

	            firstLoop = false;

	            Slot slot = slotRepository.findByTurfAndSlotDateAndStartTime(turf, slotDate, current)
	                    .orElseGet(Slot::new);

	            slot.setTurf(turf);
	            slot.setSlotDate(slotDate);
	            slot.setStartTime(current);
	            slot.setEndTime(next);
	            slot.setSlotType(getSlotType(current));
	            slot.setBasePrice(base);
	            slot.setDiscountPercent(discount);
	            slot.setFinalPrice(Math.round(calculateSlotPrice(getSlotType(current), base, discount) * 100.0) / 100.0);
	            slot.setTournamentPrice(tournament);
	            slot.setAdvancePaymentPercentage(advance);
	            slot.setIsBooked(slot.getIsBooked() != null && slot.getIsBooked());

	            slotRepository.save(slot);
	            current = next;
	        }
	    }
	}

	private String getSlotType(LocalTime time) {
	    if (time.isBefore(LocalTime.of(4, 0))) return "Overnight";
	    if (time.isBefore(LocalTime.NOON)) return "Morning";
	    if (time.isBefore(LocalTime.of(16, 0))) return "Afternoon";
	    if (time.isBefore(LocalTime.of(20, 0))) return "Evening";
	    return "Night";
	}

	private double calculateSlotPrice(String slotType, double base, double discount) {
	    return base - (base * discount / 100);
	}

}