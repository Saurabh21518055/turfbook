package com.turfbook.model;

import jakarta.persistence.*;

@Entity
@Table(name = "owner_payment_details")
public class OwnerPaymentDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private Owner owner;

    // Bank Details
    private String accountHolderName;
    private String bankName;
    private String accountNumber;
    private String ifscCode;

    // UPI / Wallet
    private String upiId;

    // Payment Gateway Merchant IDs
    private String razorpayMerchantId;
    private String razorpayKeyId;
    private String razorpayKeySecret;

    // Stripe support (optional)
    private String stripeAccountId;

    // PAYTM merchant details (optional)
    private String paytmMerchantId;

    // Flags
    private Boolean isVerified = false; 
    private Boolean isActive = true;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Owner getOwner() { return owner; }
    public void setOwner(Owner owner) { this.owner = owner; }

    public String getAccountHolderName() { return accountHolderName; }
    public void setAccountHolderName(String accountHolderName) { this.accountHolderName = accountHolderName; }

    public String getBankName() { return bankName; }
    public void setBankName(String bankName) { this.bankName = bankName; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getIfscCode() { return ifscCode; }
    public void setIfscCode(String ifscCode) { this.ifscCode = ifscCode; }

    public String getUpiId() { return upiId; }
    public void setUpiId(String upiId) { this.upiId = upiId; }

    public String getRazorpayMerchantId() { return razorpayMerchantId; }
    public void setRazorpayMerchantId(String razorpayMerchantId) { this.razorpayMerchantId = razorpayMerchantId; }

    public String getRazorpayKeyId() { return razorpayKeyId; }
    public void setRazorpayKeyId(String razorpayKeyId) { this.razorpayKeyId = razorpayKeyId; }

    public String getRazorpayKeySecret() { return razorpayKeySecret; }
    public void setRazorpayKeySecret(String razorpayKeySecret) { this.razorpayKeySecret = razorpayKeySecret; }

    public String getStripeAccountId() { return stripeAccountId; }
    public void setStripeAccountId(String stripeAccountId) { this.stripeAccountId = stripeAccountId; }

    public String getPaytmMerchantId() { return paytmMerchantId; }
    public void setPaytmMerchantId(String paytmMerchantId) { this.paytmMerchantId = paytmMerchantId; }

    public Boolean getIsVerified() { return isVerified; }
    public void setIsVerified(Boolean isVerified) { this.isVerified = isVerified; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}
