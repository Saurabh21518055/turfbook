package com.turfbook.model;


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "owner_temp")
public class OwnerTemp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long owner_id;

    private String ownerName;
    private String contactNo;
    private String email;
    private String password;
    private String turfName;
    private String turfSize;
    private String locationUrl;
    private String state;
    private String city;
    private String area;
    private String address;
    private Double pricePerHour;
    private Float discount;
    private Double tournamentSlotPrice;
    private Boolean isApproved = false;
    private LocalDateTime createdDate = LocalDateTime.now();
    private Float advancePaymentPercentage;
//    private Double advancePaymentPercentage = 0.0;
    @Lob
    @Column(name = "image_data", columnDefinition = "LONGBLOB")
    private byte[] imageData;

    private String imageFileName;
    private String imageContentType;

    // Getters & Setters
    public Long getId() { return owner_id; }
    public void setId(Long id) { this.owner_id = id; }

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

    public Boolean getIsApproved() { return isApproved; }
    public void setIsApproved(Boolean isApproved) { this.isApproved = isApproved; }

    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }

    public byte[] getImageData() { return imageData; }
    public void setImageData(byte[] imageData) { this.imageData = imageData; }

    public String getImageFileName() { return imageFileName; }
    public void setImageFileName(String imageFileName) { this.imageFileName = imageFileName; }

    public String getImageContentType() { return imageContentType; }
    public void setImageContentType(String imageContentType) { this.imageContentType = imageContentType; }
 // Getter
    public Float getAdvancePaymentPercentage() {
        return advancePaymentPercentage;
    }

    // Setter
    public void setAdvancePaymentPercentage(Float advancePaymentPercentage) {
        this.advancePaymentPercentage = advancePaymentPercentage;
    }
}
