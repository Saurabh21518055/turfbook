//package com.turfbook.dto;
//
//import com.turfbook.model.Slot;
//
//public record SlotDTO(
//        Long slotId,
//        String slotDate,
//        String startTime,
//        String endTime,
//        double basePrice,
//        double discountPercent,
//        double finalPrice,
//        Double tournamentPrice,              // <-- may be null
//        Double advancePaymentPercentage,     // <-- may be null
//        boolean isBooked,
//        String slotType
//) {
//
//    public static SlotDTO fromEntity(Slot s) {
//        return new SlotDTO(
//                s.getSlotId(),
//                s.getSlotDate() != null ? s.getSlotDate().toString() : null,
//                s.getStartTime() != null ? s.getStartTime().toString() : null,
//                s.getEndTime() != null ? s.getEndTime().toString() : null,
//
//                s.getBasePrice() != null ? s.getBasePrice() : 0.0,
//                s.getDiscountPercent() != null ? s.getDiscountPercent() : 0.0,
//                s.getFinalPrice() != null ? s.getFinalPrice() : 0.0,
//
//                s.getTournamentPrice(),           // can be null; frontend will hide tournament option
//                s.getAdvancePaymentPercentage(),  // can be null
//
//                s.getIsBooked() != null && s.getIsBooked(),
//
//                s.getSlotType()
//        );
//    }
//}

//import com.turfbook.model.Slot;
//
//public class SlotDTO {
//    public Long slotId;
//    public String slotDate;
//    public String startTime;
//    public String endTime;
//    public Double basePrice;
//    public Double discountPercent;
//    public Double finalPrice;
//    public Double tournamentPrice;
//    public Double advancePaymentPercentage;
//    public Boolean isBooked;
//    public String slotType;
//    public String turfName;  // add this
//
//    public static SlotDTO fromEntity(Slot s) {
//        SlotDTO dto = new SlotDTO();
//        dto.slotId = s.getSlotId();
//        dto.slotDate = s.getSlotDate().toString();
//        dto.startTime = s.getStartTime().toString();
//        dto.endTime = s.getEndTime().toString();
//        dto.basePrice = s.getBasePrice();
//        dto.discountPercent = s.getDiscountPercent();
//        dto.finalPrice = s.getFinalPrice();
//        dto.tournamentPrice = s.getTournamentPrice();
//        dto.advancePaymentPercentage = s.getAdvancePaymentPercentage();
//        dto.isBooked = s.getIsBooked();
//        dto.slotType = s.getSlotType();
//        dto.turfName = s.getTurf().getName();  // fetch turf name from entity
//        return dto;
//    }
//}
//

//package com.turfbook.dto;
//
//import java.time.LocalDate;
//import java.time.LocalTime;
//
//import com.turfbook.model.Slot;
//
//public class SlotDTO {
//    private Long slotId;
//    private Long turfId;
//    private String turfName;   // <-- New
//    private LocalDate slotDate;
//    private LocalTime startTime;
//    private LocalTime endTime;
//    private int basePrice;
//    private int tournamentPrice;
//    private boolean isBooked;
//
//    // Getters and setters
//    public Long getSlotId() { return slotId; }
//    public void setSlotId(Long slotId) { this.slotId = slotId; }
//
//    public Long getTurfId() { return turfId; }
//    public void setTurfId(Long turfId) { this.turfId = turfId; }
//
//    public String getTurfName() { return turfName; }
//    public void setTurfName(String turfName) { this.turfName = turfName; }
//
//    public LocalDate getSlotDate() { return slotDate; }
//    public void setSlotDate(LocalDate slotDate) { this.slotDate = slotDate; }
//
//    public LocalTime getStartTime() { return startTime; }
//    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }
//
//    public LocalTime getEndTime() { return endTime; }
//    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }
//
//    public int getBasePrice() { return basePrice; }
//    public void setBasePrice(int basePrice) { this.basePrice = basePrice; }
//
//    public int getTournamentPrice() { return tournamentPrice; }
//    public void setTournamentPrice(int tournamentPrice) { this.tournamentPrice = tournamentPrice; }
//
//    public boolean isBooked() { return isBooked; }
//    public void setBooked(boolean isBooked) { this.isBooked = isBooked; }
//
//    // Mapping method
//    public static SlotDTO fromEntity(Slot slot) {
//        SlotDTO dto = new SlotDTO();
//        dto.setSlotId(slot.getSlotId());
//        dto.setTurfId(slot.getTurf().getTurfId());
//        dto.setTurfName(slot.getTurf().getTurfName()); // <-- Set turfName
//        dto.setSlotDate(slot.getSlotDate());
//        dto.setStartTime(slot.getStartTime());
//        dto.setEndTime(slot.getEndTime());
//        dto.setBasePrice(slot.getBasePrice());
//        dto.setTournamentPrice(slot.getTournamentPrice());
//        dto.setBooked(slot.isBooked());
//        return dto;
//    }
//}

package com.turfbook.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import com.turfbook.model.Slot;

public class SlotDTO {
    private Long slotId;
    private Long turfId;
    private String turfName;
    private LocalDate slotDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String slotType;

    private Double basePrice;
    private Double discountPercent;
    private Double finalPrice;
    private Double tournamentPrice;
    private Double advancePaymentPercentage;

    private Boolean isBooked;

    // Getters and setters
    public Long getSlotId() { return slotId; }
    public void setSlotId(Long slotId) { this.slotId = slotId; }

    public Long getTurfId() { return turfId; }
    public void setTurfId(Long turfId) { this.turfId = turfId; }

    public String getTurfName() { return turfName; }
    public void setTurfName(String turfName) { this.turfName = turfName; }

    public LocalDate getSlotDate() { return slotDate; }
    public void setSlotDate(LocalDate slotDate) { this.slotDate = slotDate; }

    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }

    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }

    public String getSlotType() { return slotType; }
    public void setSlotType(String slotType) { this.slotType = slotType; }

    public Double getBasePrice() { return basePrice; }
    public void setBasePrice(Double basePrice) { this.basePrice = basePrice; }

    public Double getDiscountPercent() { return discountPercent; }
    public void setDiscountPercent(Double discountPercent) { this.discountPercent = discountPercent; }

    public Double getFinalPrice() { return finalPrice; }
    public void setFinalPrice(Double finalPrice) { this.finalPrice = finalPrice; }

    public Double getTournamentPrice() { return tournamentPrice; }
    public void setTournamentPrice(Double tournamentPrice) { this.tournamentPrice = tournamentPrice; }

    public Double getAdvancePaymentPercentage() { return advancePaymentPercentage; }
    public void setAdvancePaymentPercentage(Double advancePaymentPercentage) { this.advancePaymentPercentage = advancePaymentPercentage; }

    public Boolean getIsBooked() { return isBooked; }
    public void setIsBooked(Boolean isBooked) { this.isBooked = isBooked; }

    // Mapping method
    public static SlotDTO fromEntity(Slot slot) {
        SlotDTO dto = new SlotDTO();
        dto.setSlotId(slot.getSlotId());
        dto.setTurfId(slot.getTurf().getTurfId());
        dto.setTurfName(slot.getTurf().getTurfName());
        dto.setSlotDate(slot.getSlotDate());
        dto.setStartTime(slot.getStartTime());
        dto.setEndTime(slot.getEndTime());
        dto.setSlotType(slot.getSlotType());
        dto.setBasePrice(slot.getBasePrice());
        dto.setDiscountPercent(slot.getDiscountPercent());
        dto.setFinalPrice(slot.getFinalPrice());
        dto.setTournamentPrice(slot.getTournamentPrice());
        dto.setAdvancePaymentPercentage(slot.getAdvancePaymentPercentage());
        dto.setIsBooked(slot.getIsBooked());
        return dto;
    }
}

