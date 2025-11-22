//
//
//
//package com.turfbook.dto;
//
//import jakarta.validation.constraints.*;
//
//public class OwnerRegistrationDto {
//
//    @NotBlank private String ownerName;
//    @NotBlank private String contactNo;
//    @Email @NotBlank private String email;
//    @NotBlank private String password;
//    @NotBlank private String turfName;
//    private String turfSize;
//    private String locationUrl;
//    private String state;
//    private String city;
//    private String area;
//    private String address;
//    private Double pricePerHour;
//    private Float discount;
//    private Double tournamentSlotPrice; // optional
//    private Float advancePaymentPercentage; // ✅ new field
//
//    // Getters & Setters
//    public String getOwnerName() { return ownerName; }
//    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }
//
//    public String getContactNo() { return contactNo; }
//    public void setContactNo(String contactNo) { this.contactNo = contactNo; }
//
//    public String getEmail() { return email; }
//    public void setEmail(String email) { this.email = email; }
//
//    public String getPassword() { return password; }
//    public void setPassword(String password) { this.password = password; }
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
//    public void setTournamentSlotPrice(Double tournamentSlotPrice) { this.tournamentSlotPrice = tournamentSlotPrice; }
//
//    public Float getAdvancePaymentPercentage() { return advancePaymentPercentage; } // ✅ getter
//    public void setAdvancePaymentPercentage(Float advancePaymentPercentage) { this.advancePaymentPercentage = advancePaymentPercentage; } // ✅ setter
//}

package com.turfbook.dto; // Package for DTO classes

import jakarta.validation.constraints.*; // Validation annotations

public class OwnerRegistrationDto {

    @NotBlank private String ownerName; // Owner's name (required)
    @NotBlank private String contactNo; // Contact number (required)
    @Email @NotBlank private String email; // Valid email (required)
    @NotBlank private String password; // Password (required)
    @NotBlank private String turfName; // Turf name (required)
    private String turfSize; // Size of the turf
    private String locationUrl; // Google map or location link
    private String state; // State of the turf
    private String city; // City of the turf
    private String area; // Area/locality
    private String address; // Full turf address
    private Double pricePerHour; // Price per hour for booking
    private Float discount; // Discount percentage
    private Double tournamentSlotPrice; // Tournament slot price (optional)
    private Float advancePaymentPercentage; // Advance payment percentage

    // Getters & Setters
    public String getOwnerName() { return ownerName; } // Get owner name
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; } // Set owner name

    public String getContactNo() { return contactNo; } // Get contact number
    public void setContactNo(String contactNo) { this.contactNo = contactNo; } // Set contact number

    public String getEmail() { return email; } // Get email
    public void setEmail(String email) { this.email = email; } // Set email

    public String getPassword() { return password; } // Get password
    public void setPassword(String password) { this.password = password; } // Set password

    public String getTurfName() { return turfName; } // Get turf name
    public void setTurfName(String turfName) { this.turfName = turfName; } // Set turf name

    public String getTurfSize() { return turfSize; } // Get turf size
    public void setTurfSize(String turfSize) { this.turfSize = turfSize; } // Set turf size

    public String getLocationUrl() { return locationUrl; } // Get location URL
    public void setLocationUrl(String locationUrl) { this.locationUrl = locationUrl; } // Set location URL

    public String getState() { return state; } // Get state
    public void setState(String state) { this.state = state; } // Set state

    public String getCity() { return city; } // Get city
    public void setCity(String city) { this.city = city; } // Set city

    public String getArea() { return area; } // Get area
    public void setArea(String area) { this.area = area; } // Set area

    public String getAddress() { return address; } // Get address
    public void setAddress(String address) { this.address = address; } // Set address

    public Double getPricePerHour() { return pricePerHour; } // Get hourly price
    public void setPricePerHour(Double pricePerHour) { this.pricePerHour = pricePerHour; } // Set hourly price

    public Float getDiscount() { return discount; } // Get discount percentage
    public void setDiscount(Float discount) { this.discount = discount; } // Set discount percentage

    public Double getTournamentSlotPrice() { return tournamentSlotPrice; } // Get tournament price
    public void setTournamentSlotPrice(Double tournamentSlotPrice) { this.tournamentSlotPrice = tournamentSlotPrice; } // Set tournament price

    public Float getAdvancePaymentPercentage() { return advancePaymentPercentage; } // Get advance payment %
    public void setAdvancePaymentPercentage(Float advancePaymentPercentage) { this.advancePaymentPercentage = advancePaymentPercentage; } // Set advance payment %
}
