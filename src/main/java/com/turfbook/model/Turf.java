//package com.turfbook.model;
//
//import jakarta.persistence.*;
//import java.time.LocalDateTime;
//import java.time.LocalTime;
//
//@Entity
//@Table(name = "turfs")
//public class Turf {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long turfId;
//
//    @ManyToOne
//    @JoinColumn(name = "owner_id")
//    private Owner owner;
//
//    private String turfName;
//    private String turfSize;
//    private String locationUrl;
//    private String state;
//    private String city;
//    private String area;
//    private String address;
//
//    private Double pricePerHour;
//    private Float discount;
//
//    private Boolean isActive = true;
////    private Boolean isSuspended = false;
//
//    private LocalTime openTime = LocalTime.of(6, 0);
//    private LocalTime closeTime = LocalTime.of(22, 0);
//
//    private LocalDateTime createdDate = LocalDateTime.now();
//
//    // NEW FIELD → Default = 0% (no advance required unless owner sets it)
//    private Double advancePaymentPercentage = 0.0;
//
//    // NEW FIELD → Turf rating
//    private Double rating = 0.0;
//
//
//    // ---------------- GETTERS & SETTERS --------------------
//
//    public Long getTurfId() { return turfId; }
//    public void setTurfId(Long turfId) { this.turfId = turfId; }
//
//    public Owner getOwner() { return owner; }
//    public void setOwner(Owner owner) { this.owner = owner; }
//
//    public String getTurfName() { return turfName; }
//    public void setTurfName(String turfName) { this.turfName = turfName; }
//
//    public String getTurfSize() { return turfSize; }
//    public void setTurfSize(String turfSize) { this.turfSize = turfSize; }
//
//    public String getLocationUrl() { return locationUrl; }
//    public void setLocationUrl(String locationUrl) { this.locationUrl = locationUrl; }
//
//    public String getState() { return state; }
//    public void setState(String state) { this.state = state; }
//
//    public String getCity() { return city; }
//    public void setCity(String city) { this.city = city; }
//
//    public String getArea() { return area; }
//    public void setArea(String area) { this.area = area; }
//
//    public String getAddress() { return address; }
//    public void setAddress(String address) { this.address = address; }
//
//    public Double getPricePerHour() { return pricePerHour; }
//    public void setPricePerHour(Double pricePerHour) { this.pricePerHour = pricePerHour; }
//
//    public Float getDiscount() { return discount; }
//    public void setDiscount(Float discount) { this.discount = discount; }
//
//    public Boolean getIsActive() { return isActive; }
//    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
//
////    public Boolean getIsSuspended() { return isSuspended; }
////    public void setIsSuspended(Boolean isSuspended) { this.isSuspended = isSuspended; }
//
//    public LocalTime getOpenTime() { return openTime; }
//    public void setOpenTime(LocalTime openTime) { this.openTime = openTime; }
//
//    public LocalTime getCloseTime() { return closeTime; }
//    public void setCloseTime(LocalTime closeTime) { this.closeTime = closeTime; }
//
//    public LocalDateTime getCreatedDate() { return createdDate; }
//    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
//
//    // New Advance Payment Getter/Setter
//    public Double getAdvancePaymentPercentage() { return advancePaymentPercentage; }
//    public void setAdvancePaymentPercentage(Double advancePaymentPercentage) {
//        this.advancePaymentPercentage = advancePaymentPercentage;
//    }
//
//    // New Rating Getter/Setter
//    public Double getRating() { return rating; }
//    public void setRating(Double rating) { this.rating = rating; }
//}
//
//
//
//package com.turfbook.model;
//
//import jakarta.persistence.*;
//import java.time.LocalDateTime;
//import java.time.LocalTime;
//import java.util.List;
//
//@Entity
//@Table(name = "turfs")
//public class Turf {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long turfId;
//
//    @ManyToOne
//    @JoinColumn(name = "owner_id")
//    private Owner owner;
//
//    private String turfName;
//    private String turfSize;
//    private String locationUrl;
//    private String state;
//    private String city;
//    private String area;
//    private String address;
//
//    private Double pricePerHour;            // REGULAR price
//    private Float discount;                 // Discount % for regular
//
//    private Double tournamentSlotPrice;     // NEW — Tournament Price
//
//    private Boolean isActive = true;
//
//    private LocalTime openTime = LocalTime.of(6, 0);
//    private LocalTime closeTime = LocalTime.of(22, 0);
//
//    private LocalDateTime createdDate = LocalDateTime.now();
//
//    // NEW — Advance payment percentage
//    private Double advancePaymentPercentage = 0.0;
//
//    // NEW — Rating
//    private Double rating = 0.0;
//
//    
////    @OneToMany(mappedBy = "turf", cascade = CascadeType.ALL, orphanRemoval = true)
////    private List<TurfImage> images;
////
////    @OneToMany(mappedBy = "turf", cascade = CascadeType.ALL, orphanRemoval = true)
////    private List<Slot> slots;
//
//    // ---------------- GETTERS & SETTERS --------------------
//
//    public Long getTurfId() { return turfId; }
//    public void setTurfId(Long turfId) { this.turfId = turfId; }
//
//    public Owner getOwner() { return owner; }
//    public void setOwner(Owner owner) { this.owner = owner; }
//
//    public String getTurfName() { return turfName; }
//    public void setTurfName(String turfName) { this.turfName = turfName; }
//
//    public String getTurfSize() { return turfSize; }
//    public void setTurfSize(String turfSize) { this.turfSize = turfSize; }
//
//    public String getLocationUrl() { return locationUrl; }
//    public void setLocationUrl(String locationUrl) { this.locationUrl = locationUrl; }
//
//    public String getState() { return state; }
//    public void setState(String state) { this.state = state; }
//
//    public String getCity() { return city; }
//    public void setCity(String city) { this.city = city; }
//
//    public String getArea() { return area; }
//    public void setArea(String area) { this.area = area; }
//
//    public String getAddress() { return address; }
//    public void setAddress(String address) { this.address = address; }
//
//    public Double getPricePerHour() { return pricePerHour; }
//    public void setPricePerHour(Double pricePerHour) { this.pricePerHour = pricePerHour; }
//
//    public Float getDiscount() { return discount; }
//    public void setDiscount(Float discount) { this.discount = discount; }
//
//    public Double getTournamentSlotPrice() { return tournamentSlotPrice; }
//    public void setTournamentSlotPrice(Double tournamentSlotPrice) {
//        this.tournamentSlotPrice = tournamentSlotPrice;
//    }
//
//    public Boolean getIsActive() { return isActive; }
//    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
//
//    public LocalTime getOpenTime() { return openTime; }
//    public void setOpenTime(LocalTime openTime) { this.openTime = openTime; }
//
//    public LocalTime getCloseTime() { return closeTime; }
//    public void setCloseTime(LocalTime closeTime) { this.closeTime = closeTime; }
//
//    public LocalDateTime getCreatedDate() { return createdDate; }
//    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
//
//    public Double getAdvancePaymentPercentage() { return advancePaymentPercentage; }
//    public void setAdvancePaymentPercentage(Double advancePaymentPercentage) {
//        this.advancePaymentPercentage = advancePaymentPercentage;
//    }
//
//    public Double getRating() { return rating; }
//    public void setRating(Double rating) { this.rating = rating; }
//	
////    public List<TurfImage> getImages() {
////		return images;
////	}
////	public void setImages(List<TurfImage> images) {
////		this.images = images;
////	}
////	public List<Slot> getSlots() {
////		return slots;
////	}
////	public void setSlots(List<Slot> slots) {
////		this.slots = slots;
////	}
////    
//    
//}

//--

package com.turfbook.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "turfs")
public class Turf {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long turfId;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private Owner owner;

    private String turfName;
    private String turfSize;
    private String locationUrl;
    private String state;
    private String city;
    private String area;
    private String address;

    private Double pricePerHour;            // REGULAR price
    private Float discount;                 // Discount % for regular

    private Double tournamentSlotPrice;     // NEW — Tournament Price

    private Boolean isActive = true;

    private LocalTime openTime = LocalTime.of(6, 0);
    private LocalTime closeTime = LocalTime.of(22, 0);

    private LocalDateTime createdDate = LocalDateTime.now();

    // NEW — Advance payment percentage
    private Double advancePaymentPercentage = 0.0;

    // NEW — Rating
    private Double rating = 0.0;

//    // OneToMany relationship to TurfImage
//    @OneToMany(mappedBy = "turf", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<TurfImage> images;
//
//    @OneToMany(mappedBy = "turf", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<Slot> slots;
    @OneToMany(mappedBy = "turf", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<TurfImage> images;

    @OneToMany(mappedBy = "turf", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Slot> slots;


    // ---------------- GETTERS & SETTERS --------------------

    public Long getTurfId() { return turfId; }
    public void setTurfId(Long turfId) { this.turfId = turfId; }

    public Owner getOwner() { return owner; }
    public void setOwner(Owner owner) { this.owner = owner; }

    public String getTurfName() { return turfName; }
    public void setTurfName(String turfName) { this.turfName = turfName; }

    public String getTurfSize() { return turfSize; }
    public void setTurfSize(String turfSize) { this.turfSize = turfSize; }

    public String getLocationUrl() { return locationUrl; }
    public void setLocationUrl(String locationUrl) { this.locationUrl = locationUrl; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Double getPricePerHour() { return pricePerHour; }
    public void setPricePerHour(Double pricePerHour) { this.pricePerHour = pricePerHour; }

    public Float getDiscount() { return discount; }
    public void setDiscount(Float discount) { this.discount = discount; }

    public Double getTournamentSlotPrice() { return tournamentSlotPrice; }
    public void setTournamentSlotPrice(Double tournamentSlotPrice) { this.tournamentSlotPrice = tournamentSlotPrice; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public LocalTime getOpenTime() { return openTime; }
    public void setOpenTime(LocalTime openTime) { this.openTime = openTime; }

    public LocalTime getCloseTime() { return closeTime; }
    public void setCloseTime(LocalTime closeTime) { this.closeTime = closeTime; }

    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }

    public Double getAdvancePaymentPercentage() { return advancePaymentPercentage; }
    public void setAdvancePaymentPercentage(Double advancePaymentPercentage) { this.advancePaymentPercentage = advancePaymentPercentage; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    // Add getter for images
    public List<TurfImage> getImages() {
        return images;
    }

    // Add setter for images
    public void setImages(List<TurfImage> images) {
        this.images = images;
    }
    public List<Slot> getSlots() {
        return slots;
    }

    public void setSlots(List<Slot> slots) {
        this.slots = slots;
    }
}


