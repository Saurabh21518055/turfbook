//package com.turfbook.dto;
//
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
//}


package com.turfbook.dto;

import jakarta.validation.constraints.*;

public class OwnerRegistrationDto {

    @NotBlank private String ownerName;
    @NotBlank private String contactNo;
    @Email @NotBlank private String email;
    @NotBlank private String password;
    @NotBlank private String turfName;
    private String turfSize;
    private String locationUrl;
    private String state;
    private String city;
    private String area;
    private String address;
    private Double pricePerHour;
    private Float discount;
    private Double tournamentSlotPrice; // optional
    private Float advancePaymentPercentage; // ✅ new field

    // Getters & Setters
    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public String getContactNo() { return contactNo; }
    public void setContactNo(String contactNo) { this.contactNo = contactNo; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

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

    public Float getAdvancePaymentPercentage() { return advancePaymentPercentage; } // ✅ getter
    public void setAdvancePaymentPercentage(Float advancePaymentPercentage) { this.advancePaymentPercentage = advancePaymentPercentage; } // ✅ setter
}
