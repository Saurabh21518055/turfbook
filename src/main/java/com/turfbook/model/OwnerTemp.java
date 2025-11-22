//package com.turfbook.model;
//
//
//import jakarta.persistence.*;
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "owner_temp")
//public class OwnerTemp {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long owner_id;
//
//    private String ownerName;
//    private String contactNo;
//    private String email;
//    private String password;
//    private String turfName;
//    private String turfSize;
//    private String locationUrl;
//    private String state;
//    private String city;
//    private String area;
//    private String address;
//    private Double pricePerHour;
//    private Float discount;
//    private Double tournamentSlotPrice;
//    private Boolean isApproved = false;
//    private LocalDateTime createdDate = LocalDateTime.now();
//    private Float advancePaymentPercentage;
////    private Double advancePaymentPercentage = 0.0;
//    @Lob
//    @Column(name = "image_data", columnDefinition = "LONGBLOB")
//    private byte[] imageData;
//
//    private String imageFileName;
//    private String imageContentType;
//
//    // Getters & Setters
//    public Long getId() { return owner_id; }
//    public void setId(Long id) { this.owner_id = id; }
//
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
//    public Boolean getIsApproved() { return isApproved; }
//    public void setIsApproved(Boolean isApproved) { this.isApproved = isApproved; }
//
//    public LocalDateTime getCreatedDate() { return createdDate; }
//    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
//
//    public byte[] getImageData() { return imageData; }
//    public void setImageData(byte[] imageData) { this.imageData = imageData; }
//
//    public String getImageFileName() { return imageFileName; }
//    public void setImageFileName(String imageFileName) { this.imageFileName = imageFileName; }
//
//    public String getImageContentType() { return imageContentType; }
//    public void setImageContentType(String imageContentType) { this.imageContentType = imageContentType; }
// // Getter
//    public Float getAdvancePaymentPercentage() {
//        return advancePaymentPercentage;
//    }
//
//    // Setter
//    public void setAdvancePaymentPercentage(Float advancePaymentPercentage) {
//        this.advancePaymentPercentage = advancePaymentPercentage;
//    }
//}

package com.turfbook.model; // Package where the model class is stored

import jakarta.persistence.*; // JPA imports for database mapping
import java.time.LocalDateTime; // Import for date and time

@Entity // Marks this class as a database entity
@Table(name = "owner_temp") // Maps this entity to owner_temp table
public class OwnerTemp {

    @Id // Marks as primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment ID
    private Long owner_id; // Owner ID

    private String ownerName; // Owner's name
    private String contactNo; // Owner's contact number
    private String email; // Owner's email
    private String password; // Owner's password
    private String turfName; // Name of the turf
    private String turfSize; // Size of the turf
    private String locationUrl; // Google map/location link
    private String state; // State of the turf
    private String city; // City of the turf
    private String area; // Area or locality
    private String address; // Full turf address
    private Double pricePerHour; // Price per hour for booking
    private Float discount; // Discount percentage
    private Double tournamentSlotPrice; // Tournament slot price
    private Boolean isApproved = false; // Turf approval status
    private LocalDateTime createdDate = LocalDateTime.now(); // Record created time
    private Float advancePaymentPercentage; // Advance payment percentage
//    private Double advancePaymentPercentage = 0.0; // Old unused field

    @Lob // Large object for storing big data
    @Column(name = "image_data", columnDefinition = "LONGBLOB") // Store large image data
    private byte[] imageData; // Turf image in bytes

    private String imageFileName; // Image file name
    private String imageContentType; // Image type (jpg/png etc.)

    // Getters & Setters
    public Long getId() { return owner_id; } // Get owner ID
    public void setId(Long id) { this.owner_id = id; } // Set owner ID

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

    public String getLocationUrl() { return locationUrl; } // Get location link
    public void setLocationUrl(String locationUrl) { this.locationUrl = locationUrl; } // Set location link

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

    public Float getDiscount() { return discount; } // Get discount
    public void setDiscount(Float discount) { this.discount = discount; } // Set discount

    public Double getTournamentSlotPrice() { return tournamentSlotPrice; } // Get tournament price
    public void setTournamentSlotPrice(Double tournamentSlotPrice) { this.tournamentSlotPrice = tournamentSlotPrice; } // Set tournament price

    public Boolean getIsApproved() { return isApproved; } // Get approval status
    public void setIsApproved(Boolean isApproved) { this.isApproved = isApproved; } // Set approval status

    public LocalDateTime getCreatedDate() { return createdDate; } // Get created date
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; } // Set created date

    public byte[] getImageData() { return imageData; } // Get image data
    public void setImageData(byte[] imageData) { this.imageData = imageData; } // Set image data

    public String getImageFileName() { return imageFileName; } // Get file name
    public void setImageFileName(String imageFileName) { this.imageFileName = imageFileName; } // Set file name

    public String getImageContentType() { return imageContentType; } // Get content type
    public void setImageContentType(String imageContentType) { this.imageContentType = imageContentType; } // Set content type

    public Float getAdvancePaymentPercentage() { return advancePaymentPercentage; } // Get advance payment percentage
    public void setAdvancePaymentPercentage(Float advancePaymentPercentage) { this.advancePaymentPercentage = advancePaymentPercentage; } // Set advance payment percentage
}

