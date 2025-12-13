//package com.turfbook.service;
//
//import java.time.LocalDate;
//import java.time.LocalTime;
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Service;
//
//import com.turfbook.model.Slot;
//import com.turfbook.model.Turf;
//import com.turfbook.repository.SlotRepository;
//import com.turfbook.repository.TurfRepository;
//
////public class SlotSchedulerService {
////
////}
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDate;
//import java.time.LocalTime;
//import java.util.List;
//
//@Service
//public class SlotSchedulerService {
//
//    @Autowired
//    private TurfRepository turfRepository;
//
//    @Autowired
//    private SlotRepository slotRepository;
//
//    /**
//     * Runs every day at midnight (IST)
//     * Maintains 30-day rolling slot schedule
//     */
////    @Scheduled(cron = "0 0 0 * * *", zone = "Asia/Kolkata")
////    @Scheduled(cron = "*/30 * * * * *")
//    @Scheduled(cron = "0 0 0 * * *", zone = "Asia/Kolkata")
//
//    public void addDailySlots() {
//
//        LocalDate today = LocalDate.now();
//        LocalDate expectedLastDate = today.plusDays(29); // always keep 30 days
//
//        List<Turf> turfs = turfRepository.findAll();
//
//        for (Turf turf : turfs) {
//
//            // Fetch last slot date for this turf
//            LocalDate lastSlotDate = slotRepository.findLastSlotDateByTurf(turf.getTurfId())
//                    .orElse(today.minusDays(1));
//
//            // Add exactly one day only
//            if (lastSlotDate.isBefore(expectedLastDate)) {
//                LocalDate newDate = lastSlotDate.plusDays(1);
//                generateSlotsForDay(turf, newDate);
//            }
//        }
//    }
//
//
//    /** Generate slots for a single date */
//    private void generateSlotsForDay(Turf turf, LocalDate date) {
//
//        LocalTime open = turf.getOpenTime() != null ? turf.getOpenTime() : LocalTime.of(6, 0);
//        LocalTime close = turf.getCloseTime() != null ? turf.getCloseTime() : LocalTime.of(22, 0);
//
//        double basePrice = turf.getPricePerHour();
//        double discount = turf.getDiscount() != null ? turf.getDiscount() : 0.0;
//        double finalPrice = basePrice - (basePrice * discount / 100);
//
//        double tournamentPrice = turf.getTournamentSlotPrice() != null ? turf.getTournamentSlotPrice() : 0.0;
//        double advancePercent = turf.getAdvancePaymentPercentage() != null ? turf.getAdvancePaymentPercentage() : 0.0;
//
//        // NORMAL CASE (same day)
//        if (!close.isBefore(open)) {
//            generateSlots(turf, date, open, close, basePrice, discount, finalPrice, tournamentPrice, advancePercent);
//        }
//        // OVERNIGHT CASE (close time is next day)
//        else {
//            generateSlots(turf, date, open, LocalTime.of(23, 59),
//                    basePrice, discount, finalPrice, tournamentPrice, advancePercent);
//
//            generateSlots(turf, date.plusDays(1), LocalTime.MIDNIGHT, close,
//                    basePrice, discount, finalPrice, tournamentPrice, advancePercent);
//        }
//    }
//
//
//    /** Internal slot creation method */
//    private void generateSlots(Turf turf, LocalDate date,
//                               LocalTime start, LocalTime end,
//                               double base, double discount, double finalPrice,
//                               double tournamentPrice, double advancePercent) {
//
//        LocalTime current = start;
//
//        while (current.isBefore(end)) {
//
//            LocalTime next = current.plusHours(1);
//            if (next.isAfter(end)) next = end;
//
//            Slot slot = new Slot();
//            slot.setTurf(turf);
//            slot.setSlotDate(date);
//            slot.setStartTime(current);
//            slot.setEndTime(next);
//            slot.setSlotType(getSlotType(current));
//
//            // pricing
//            slot.setBasePrice(base);
//            slot.setDiscountPercent(discount);
//            slot.setFinalPrice(finalPrice);
//
//            // new fields
//            slot.setTournamentPrice(tournamentPrice);
//            slot.setAdvancePaymentPercentage(advancePercent);
//
//            slot.setIsBooked(false);
//
//            slotRepository.save(slot);
//
//            current = next;
//        }
//    }
//
//
//    /** Slot category label */
//    private String getSlotType(LocalTime t) {
//        if (t.isBefore(LocalTime.NOON)) return "Morning";
//        if (t.isBefore(LocalTime.of(17, 0))) return "Afternoon";
//        if (t.isBefore(LocalTime.of(20, 0))) return "Evening";
//        return "Night";
//    }
//}
//
//

//----------

//@Service
//public class SlotSchedulerService {
//
//    @Autowired
//    private TurfRepository turfRepository;
//
//    @Autowired
//    private SlotRepository slotRepository;
//
//    /** Runs daily at midnight */
//    @Scheduled(cron = "0 0 0 * * *", zone = "Asia/Kolkata")
//    public void addDailySlots() {
//
//        LocalDate today = LocalDate.now();
//        LocalDate expectedLastDate = today.plusDays(29);
//
//        List<Turf> turfs = turfRepository.findAll();
//
//        for (Turf turf : turfs) {
//
//            LocalDate lastSlotDate = slotRepository
//                    .findLastSlotDateByTurf(turf.getTurfId())
//                    .orElse(today.minusDays(1));
//
//            if (lastSlotDate.isBefore(expectedLastDate)) {
//
//                LocalDate newDate = lastSlotDate.plusDays(1);
//
//                generateSlotsForDate(turf, lastSlotDate, newDate);
//            }
//        }
//    }
//
//    /**
//     * Generate slots for newDate based on previousDate slot prices.
//     */
//    private void generateSlotsForDate(Turf turf, LocalDate previousDate, LocalDate newDate) {
//
//        // Fetch previous-day slots
//        List<Slot> previousSlots =
//                slotRepository.findSlotsByTurfIdAndDate(turf.getTurfId(), previousDate);
//
//        // If no slots exist (first time generation)
//        if (previousSlots.isEmpty()) {
//            generateSlotsFromTurfDefaults(turf, newDate);
//            return;
//        }
//
//        // Create new slots for newDate same as previous day
//        for (Slot prev : previousSlots) {
//
//            Slot slot = new Slot();
//            slot.setTurf(turf);
//            slot.setSlotDate(newDate);
//
//            // Same timing & slot type as previous day
//            slot.setStartTime(prev.getStartTime());
//            slot.setEndTime(prev.getEndTime());
//            slot.setSlotType(prev.getSlotType());
//
//            // COPY EXACT PRICES FROM PREVIOUS DAY
//            slot.setBasePrice(prev.getBasePrice());
//            slot.setDiscountPercent(prev.getDiscountPercent());
//            slot.setFinalPrice(prev.getFinalPrice());
//
//            // Turf fields must sync daily
//            slot.setTournamentPrice(turf.getTournamentSlotPrice());
//            slot.setAdvancePaymentPercentage(turf.getAdvancePaymentPercentage());
//
//            slot.setIsBooked(false);
//
//            slotRepository.save(slot);
//        }
//    }
//
//    /**
//     * If no previous-day slots exist → use Turf price_per_hour + discount
//     */
//    private void generateSlotsFromTurfDefaults(Turf turf, LocalDate date) {
//
//        LocalTime open = turf.getOpenTime() != null ? turf.getOpenTime() : LocalTime.of(6, 0);
//        LocalTime close = turf.getCloseTime() != null ? turf.getCloseTime() : LocalTime.of(22, 0);
//
//        double base = turf.getPricePerHour();
//        double discount = turf.getDiscount() != null ? turf.getDiscount() : 0.0;
//        double finalPrice = base - (base * discount / 100);
//
//        double tournament = turf.getTournamentSlotPrice() != null ? turf.getTournamentSlotPrice() : 0.0;
//        double advance = turf.getAdvancePaymentPercentage() != null
//                ? turf.getAdvancePaymentPercentage()
//                : 0.0;
//
//        LocalTime current = open;
//
//        while (current.isBefore(close)) {
//
//            LocalTime next = current.plusHours(1);
//            if (next.isAfter(close)) next = close;
//
//            Slot slot = new Slot();
//            slot.setTurf(turf);
//            slot.setSlotDate(date);
//            slot.setStartTime(current);
//            slot.setEndTime(next);
//            slot.setSlotType(getSlotType(current));
//
//            slot.setBasePrice(base);
//            slot.setDiscountPercent(discount);
//            slot.setFinalPrice(finalPrice);
//
//            slot.setTournamentPrice(tournament);
//            slot.setAdvancePaymentPercentage(advance);
//
//            slot.setIsBooked(false);
//
//            slotRepository.save(slot);
//
//            current = next;
//        }
//    }
//
//    /** Slot Category Labels */
//    private String getSlotType(LocalTime t) {
//        if (t.isBefore(LocalTime.NOON)) return "Morning";
//        if (t.isBefore(LocalTime.of(17, 0))) return "Afternoon";
//        if (t.isBefore(LocalTime.of(20, 0))) return "Evening";
//        return "Night";
//    }
//}
//
