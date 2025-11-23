package com.turfbook.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class UpdateTurfTimingRequestDto {

    @NotNull(message = "Turf ID cannot be null") // Turf ID must be provided
    private Long turfId;

    @NotNull(message = "Start time cannot be null") // Start time must be provided
    @Pattern(regexp = "^([01]\\d|2[0-3]):([0-5]\\d)$", message = "Start time must be in HH:mm format")
    private String startTime; // format "HH:mm"

    @NotNull(message = "End time cannot be null") // End time must be provided
    @Pattern(regexp = "^([01]\\d|2[0-3]):([0-5]\\d)$", message = "End time must be in HH:mm format")
    private String endTime; // format "HH:mm"

    // Getters & Setters
    public Long getTurfId() { return turfId; }
    public void setTurfId(Long turfId) { this.turfId = turfId; }
    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }
}
