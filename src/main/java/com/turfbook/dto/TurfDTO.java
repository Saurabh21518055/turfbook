package com.turfbook.dto;

import java.util.List;
//its in availabee turfs
public class TurfDTO {

    private Long turfId;
    private String turfName;
    private String location;
    private Double pricePerHour;
    private Float discount;
    private Double tournamentSlotPrice;
    private Double rating;
    private List<String> facilities;
    private List<String> imageUrls;
    private Double discountedPrice; // Discounted price field
//    private String mapUrl;// new fieldd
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

    public Double getTournamentSlotPrice() { return tournamentSlotPrice; }
    public void setTournamentSlotPrice(Double tournamentSlotPrice) { this.tournamentSlotPrice = tournamentSlotPrice; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public List<String> getFacilities() { return facilities; }
    public void setFacilities(List<String> facilities) { this.facilities = facilities; }

    public List<String> getImageUrls() { return imageUrls; }
    public void setImageUrls(List<String> imageUrls) { this.imageUrls = imageUrls; }
    public Double getDiscountedPrice() { return discountedPrice; }
    public void setDiscountedPrice(Double discountedPrice) { this.discountedPrice = discountedPrice; }

//    public String getMapUrl() { return mapUrl; }
//    public void setMapUrl(String mapUrl) { this.mapUrl = mapUrl; }
}
