package com.turfbook.dto;

import java.util.List;
//see turf details at user side
public class TurfDetailsDTO {  

    private Long turfId;
    private String turfName;
    private String location;
    private Double pricePerHour;
    private Float discount;
    private Double discountedPrice;
    private Double tournamentSlotPrice;
    private Double rating;
    private List<String> imageUrls;
    private List<String> facilities;
    private List<String> reviews;  // Using simple strings for now
    private String mapUrl;
    private String description;

    // Getters and Setters

    public Long getTurfId() { return turfId; }
    public void setTurfId(Long turfId) { this.turfId = turfId; }

    public String getTurfName() { return turfName; }
    public void setTurfName(String turfName) { this.turfName = turfName; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public Double getPricePerHour() { return pricePerHour; }
    public void setPricePerHour(Double pricePerHour) { this.pricePerHour = pricePerHour; }

    public Float getDiscount() { return discount; }
    public void setDiscount(Float discount) { this.discount = discount; }

    public Double getDiscountedPrice() { return discountedPrice; }
    public void setDiscountedPrice(Double discountedPrice) { this.discountedPrice = discountedPrice; }

    public Double getTournamentSlotPrice() { return tournamentSlotPrice; }
    public void setTournamentSlotPrice(Double tournamentSlotPrice) { this.tournamentSlotPrice = tournamentSlotPrice; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public List<String> getImageUrls() { return imageUrls; }
    public void setImageUrls(List<String> imageUrls) { this.imageUrls = imageUrls; }

    public List<String> getFacilities() { return facilities; }
    public void setFacilities(List<String> facilities) { this.facilities = facilities; }

    public List<String> getReviews() { return reviews; }
    public void setReviews(List<String> reviews) { this.reviews = reviews; }

    public String getMapUrl() { return mapUrl; }
    public void setMapUrl(String mapUrl) { this.mapUrl = mapUrl; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
