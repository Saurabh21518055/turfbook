package com.turfbook.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    @ManyToOne
    @JoinColumn(name = "slot_id", nullable = false)
    private Slot slot;

    @ManyToOne
    @JoinColumn(name = "turf_id", nullable = false)
    private Turf turf;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private Double totalAmount;       // Slot final price after discount
    private Double advanceAmount;     // Calculated from totalAmount * advance %
    private Double remainingAmount;   // totalAmount - advanceAmount

    // Booking payment status
    // PENDING_ADVANCE → advance not paid
    // PENDING_REMAINING → advance paid, remaining pending
    // PAID → fully paid
    private String paymentStatus = "PENDING_ADVANCE";

    private String advancePaymentTxnId;    // Transaction ID for advance
    private String remainingPaymentTxnId;  // Transaction ID for remaining

    private LocalDateTime bookingTime = LocalDateTime.now();
    private LocalDateTime advancePaidTime;
    private LocalDateTime remainingPaidTime;

    private Boolean isCancelled = false;

    // ------------------ GETTERS & SETTERS ------------------

    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }

    public Slot getSlot() { return slot; }
    public void setSlot(Slot slot) { this.slot = slot; }

    public Turf getTurf() { return turf; }
    public void setTurf(Turf turf) { this.turf = turf; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    public Double getAdvanceAmount() { return advanceAmount; }
    public void setAdvanceAmount(Double advanceAmount) { this.advanceAmount = advanceAmount; }

    public Double getRemainingAmount() { return remainingAmount; }
    public void setRemainingAmount(Double remainingAmount) { this.remainingAmount = remainingAmount; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public String getAdvancePaymentTxnId() { return advancePaymentTxnId; }
    public void setAdvancePaymentTxnId(String advancePaymentTxnId) { this.advancePaymentTxnId = advancePaymentTxnId; }

    public String getRemainingPaymentTxnId() { return remainingPaymentTxnId; }
    public void setRemainingPaymentTxnId(String remainingPaymentTxnId) { this.remainingPaymentTxnId = remainingPaymentTxnId; }

    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }

    public LocalDateTime getAdvancePaidTime() { return advancePaidTime; }
    public void setAdvancePaidTime(LocalDateTime advancePaidTime) { this.advancePaidTime = advancePaidTime; }

    public LocalDateTime getRemainingPaidTime() { return remainingPaidTime; }
    public void setRemainingPaidTime(LocalDateTime remainingPaidTime) { this.remainingPaidTime = remainingPaidTime; }

    public Boolean getIsCancelled() { return isCancelled; }
    public void setIsCancelled(Boolean isCancelled) { this.isCancelled = isCancelled; }
}
