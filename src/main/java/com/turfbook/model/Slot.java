//package com.turfbook.model;
//
//import jakarta.persistence.*;
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//import java.time.LocalTime;
//
//@Entity
//@Table(name = "slots")
//public class Slot {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long slotId;
//
//    @ManyToOne
//    @JoinColumn(name = "turf_id")
//    private Turf turf;
//
//    private LocalDate slotDate;
//    private LocalTime startTime;
//    private LocalTime endTime;
//    private String slotType;
//
//    private Double basePrice;
//    private Double discountPercent;
//    private Double finalPrice;
//
//    private Boolean isBooked = false;
//
//    private LocalDateTime createdDate = LocalDateTime.now();
//
////     NEW FIELD → copied from Turf during slot generation
//    private Double advancePaymentPercentage;
//
//    // ---------------- GETTERS & SETTERS --------------------
//
//    public Long getSlotId() { return slotId; }
//    public void setSlotId(Long slotId) { this.slotId = slotId; }
//
//    public Turf getTurf() { return turf; }
//    public void setTurf(Turf turf) { this.turf = turf; }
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
//    public String getSlotType() { return slotType; }
//    public void setSlotType(String slotType) { this.slotType = slotType; }
//
//    public Double getBasePrice() { return basePrice; }
//    public void setBasePrice(Double basePrice) { this.basePrice = basePrice; }
//
//    public Double getDiscountPercent() { return discountPercent; }
//    public void setDiscountPercent(Double discountPercent) { this.discountPercent = discountPercent; }
//
//    public Double getFinalPrice() { return finalPrice; }
//    public void setFinalPrice(Double finalPrice) { this.finalPrice = finalPrice; }
//
//    public Boolean getIsBooked() { return isBooked; }
//    public void setIsBooked(Boolean isBooked) { this.isBooked = isBooked; }
//
//    public LocalDateTime getCreatedDate() { return createdDate; }
//    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
//
////     New Advance Percentage Getter/Setter
//    public Double getAdvancePaymentPercentage() { return advancePaymentPercentage; }
//    public void setAdvancePaymentPercentage(Double advancePaymentPercentage) {
//        this.advancePaymentPercentage = advancePaymentPercentage;
//    }
//}

package com.turfbook.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "slots")
public class Slot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long slotId;

   

    private LocalDate slotDate;
    private LocalTime startTime;
    private LocalTime endTime;

    private String slotType; // Morning/Afternoon/Evening/Night

    // Regular pricing
    private Double basePrice;

    private Double discountPercent;
    private Double finalPrice;

    // NEW — Tournament price
    private Double tournamentPrice;

    private Boolean isBooked = false;

    private LocalDateTime createdDate = LocalDateTime.now();

    // NEW — Advance payment %
    private Double advancePaymentPercentage;
//    @ManyToOne
//    @JoinColumn(name = "turf_id")
//    private Turf turf;
   
    @ManyToOne
    @JoinColumn(name = "turf_id")
    @JsonBackReference
    private Turf turf;
    // ---------------- GETTERS & SETTERS --------------------

    public Long getSlotId() { return slotId; }
    public void setSlotId(Long slotId) { this.slotId = slotId; }

    public Turf getTurf() { return turf; }
    public void setTurf(Turf turf) { this.turf = turf; }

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

    public Boolean getIsBooked() { return isBooked; }
    public void setIsBooked(Boolean isBooked) { this.isBooked = isBooked; }

    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }

    public Double getAdvancePaymentPercentage() { return advancePaymentPercentage; }
    public void setAdvancePaymentPercentage(Double advancePaymentPercentage) {
        this.advancePaymentPercentage = advancePaymentPercentage;
    }
}

