package com.turfbook.dto;

public class EditTurfRequestDto {

    private String turfName;
    private String turfSize;
    private String locationUrl;

    private Double pricePerHour;
    private Integer discount;
    private Integer advancePaymentPercentage;

    private Double morningPrice;
    private Double afternoonPrice;
    private Double eveningPrice;
    private Double nightPrice; // new field
    private Double overnightPrice; // ✅ Added for overnight slot
    private Double tournamentPrice;

    // Getters & Setters
    public String getTurfName() { return turfName; }
    public void setTurfName(String turfName) { this.turfName = turfName; }

    public String getTurfSize() { return turfSize; }
    public void setTurfSize(String turfSize) { this.turfSize = turfSize; }

    public String getLocationUrl() { return locationUrl; }
    public void setLocationUrl(String locationUrl) { this.locationUrl = locationUrl; }

    public Double getPricePerHour() { return pricePerHour; }
    public void setPricePerHour(Double pricePerHour) { this.pricePerHour = pricePerHour; }

    public Integer getDiscount() { return discount; }
    public void setDiscount(Integer discount) { this.discount = discount; }

    public Integer getAdvancePaymentPercentage() { return advancePaymentPercentage; }
    public void setAdvancePaymentPercentage(Integer advancePaymentPercentage) { this.advancePaymentPercentage = advancePaymentPercentage; }

    public Double getMorningPrice() { return morningPrice; }
    public void setMorningPrice(Double morningPrice) { this.morningPrice = morningPrice; }

    public Double getAfternoonPrice() { return afternoonPrice; }
    public void setAfternoonPrice(Double afternoonPrice) { this.afternoonPrice = afternoonPrice; }

    public Double getEveningPrice() { return eveningPrice; }
    public void setEveningPrice(Double eveningPrice) { this.eveningPrice = eveningPrice; }

    public Double getNightPrice() { return nightPrice; }
    public void setNightPrice(Double nightPrice) { this.nightPrice = nightPrice; }

    public Double getTournamentPrice() { return tournamentPrice; }
    public void setTournamentPrice(Double tournamentPrice) { this.tournamentPrice = tournamentPrice; }

    public Double getOvernightPrice() { return overnightPrice; } // ✅ getter
    public void setOvernightPrice(Double overnightPrice) { this.overnightPrice = overnightPrice; } // ✅ setter

}
