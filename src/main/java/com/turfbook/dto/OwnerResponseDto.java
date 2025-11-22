package com.turfbook.dto;

public class OwnerResponseDto {// at admin side to see details of owner
    private Long id;
    private String ownerName;
    private String contactNo;
    private String email;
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
    private Boolean isApproved;
    private String imageBase64;
    private Float advancePaymentPercentage;
    // Constructor
    public OwnerResponseDto(Long id, String ownerName, String contactNo, String email,
                            String turfName, String turfSize, String locationUrl,
                            String state, String city, String area, String address,
                            Double pricePerHour, Float discount, Double tournamentSlotPrice,
                            Boolean isApproved, String imageBase64,Float advancePaymentPercentage) {
        this.id = id;
        this.ownerName = ownerName;
        this.contactNo = contactNo;
        this.email = email;
        this.turfName = turfName;
        this.turfSize = turfSize;
        this.locationUrl = locationUrl;
        this.state = state;
        this.city = city;
        this.area = area;
        this.address = address;
        this.pricePerHour = pricePerHour;
        this.discount = discount;
        this.tournamentSlotPrice = tournamentSlotPrice;
        this.isApproved = isApproved;
        this.imageBase64 = imageBase64;
        this.advancePaymentPercentage=advancePaymentPercentage;
    }

    // Getters
    public Long getId() { return id; }
    public String getOwnerName() { return ownerName; }
    public String getContactNo() { return contactNo; }
    public String getEmail() { return email; }
    public String getTurfName() { return turfName; }
    public String getTurfSize() { return turfSize; }
    public String getLocationUrl() { return locationUrl; }
    public String getState() { return state; }
    public String getCity() { return city; }
    public String getArea() { return area; }
    public String getAddress() { return address; }
    public Double getPricePerHour() { return pricePerHour; }
    public Float getDiscount() { return discount; }
    public Double getTournamentSlotPrice() { return tournamentSlotPrice; }
    public Boolean getIsApproved() { return isApproved; }
    public String getImageBase64() { return imageBase64; }
    public Float getadvancePaymentPercentage() { return advancePaymentPercentage;
		
	}
}
