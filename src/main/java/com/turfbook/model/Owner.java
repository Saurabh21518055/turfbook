package com.turfbook.model; // Defines the package where the Owner entity class is located

import jakarta.persistence.*; // Imports JPA annotations for entity mapping
import java.time.LocalDateTime; // Imports class to handle date and time fields

// Marks this class as a JPA entity mapped to a database table
@Entity
// Specifies the table name in the database as "owners"
@Table(name = "owners")
public class Owner {

    @Id // Marks this field as the primary key of the table
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-generates the primary key value using the database identity strategy
    private Long ownerId; // Unique identifier for each owner

    private String ownerName; // Name of the turf owner
    private String contactNo; // Contact number of the owner
    private String email; // Email address of the owner (used for login/communication)
    private String password; // Password for owner authentication

    private Boolean isActive = true; // Indicates if the owner account is active (true = active, false = inactive)
    private LocalDateTime createdDate = LocalDateTime.now(); // Stores the date and time when the record was created
    private String otp;
    private LocalDateTime otpExpiry;

    public String getOtp() { return otp; }
    public void setOtp(String otp) { this.otp = otp; }

    public LocalDateTime getOtpExpiry() { return otpExpiry; }
    public void setOtpExpiry(LocalDateTime otpExpiry) { this.otpExpiry = otpExpiry; }


    // --- Getters and Setters ---
    public Long getOwnerId() { // Getter for ownerId
        return ownerId;
    }

    public void setOwnerId(Long ownerId) { // Setter for ownerId
        this.ownerId = ownerId;
    }

    public String getOwnerName() { // Getter for ownerName
        return ownerName;
    }

    public void setOwnerName(String ownerName) { // Setter for ownerName
        this.ownerName = ownerName;
    }

    public String getContactNo() { // Getter for contactNo
        return contactNo;
    }

    public void setContactNo(String contactNo) { // Setter for contactNo
        this.contactNo = contactNo;
    }

    public String getEmail() { // Getter for email
        return email;
    }

    public void setEmail(String email) { // Setter for email
        this.email = email;
    }

    public String getPassword() { // Getter for password
        return password;
    }

    public void setPassword(String password) { // Setter for password
        this.password = password;
    }

    public Boolean getIsActive() { // Getter for isActive
        return isActive;
    }

    public void setIsActive(Boolean isActive) { // Setter for isActive
        this.isActive = isActive;
    }

    public LocalDateTime getCreatedDate() { // Getter for createdDate
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) { // Setter for createdDate
        this.createdDate = createdDate;
    }

    // Provides a string representation of the Owner object (useful for debugging/logging)
    @Override
    public String toString() {
        return "Owner{" +
                "ownerId=" + ownerId +
                ", ownerName='" + ownerName + '\'' +
                ", contactNo='" + contactNo + '\'' +
                ", email='" + email + '\'' +
                ", isActive=" + isActive +
                ", createdDate=" + createdDate +
                '}';
    }
}
