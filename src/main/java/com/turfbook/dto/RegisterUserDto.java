//package com.turfbook.dto;
//
////public class RegisterUserDto {
////
////}
//
//
//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Pattern;
//import jakarta.validation.constraints.Size;
//
///**
// * Data Transfer Object (DTO) for user registration.
// * Used to validate input from frontend before reaching service layer.
// */
//public class RegisterUserDto {
//
//    @NotBlank(message = "Full name is required")
//    private String fullName;
//
//    @Email(message = "Provide a valid email")
//    @NotBlank(message = "Email is required")
//    private String email;
//
//    @NotBlank(message = "Password is required")
//    @Size(min = 6, message = "Password must be at least 6 characters")
//    private String password;
//
//    @NotBlank(message = "Phone number is required")
//    @Pattern(regexp = "\\d{10}", message = "Phone number must be 10 digits")
//    private String phoneNumber;
//
//    // Getters and Setters
//    public String getFullName() { return fullName; }
//    public void setFullName(String fullName) { this.fullName = fullName; }
//
//    public String getEmail() { return email; }
//    public void setEmail(String email) { this.email = email; }
//
//    public String getPassword() { return password; }
//    public void setPassword(String password) { this.password = password; }
//
//    public String getPhoneNumber() { return phoneNumber; }
//    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
//}
//

package com.turfbook.dto; // DTO package

import jakarta.validation.constraints.Email; // Validates email format
import jakarta.validation.constraints.NotBlank; // Ensures field is not empty
import jakarta.validation.constraints.Pattern; // Validates regex patterns
import jakarta.validation.constraints.Size; // Validates length constraints

/**
 * Data Transfer Object (DTO) for user registration.
 * Used to validate input from frontend before reaching service layer.
 */
public class RegisterUserDto {

    @NotBlank(message = "Full name is required") // Full name cannot be empty
    private String fullName;

    @Email(message = "Provide a valid email") // Must be valid email format
    @NotBlank(message = "Email is required") // Email cannot be empty
    private String email;

    @NotBlank(message = "Password is required") // Password cannot be empty
    @Size(min = 6, message = "Password must be at least 6 characters") // Minimum password length
    private String password;

    @NotBlank(message = "Phone number is required") // Phone cannot be empty
    @Pattern(regexp = "\\d{10}", message = "Phone number must be 10 digits") // Must be exactly 10 digits
    private String phoneNumber;

    // Getters and Setters
    public String getFullName() { return fullName; } // Getter for full name
    public void setFullName(String fullName) { this.fullName = fullName; } // Setter for full name

    public String getEmail() { return email; } // Getter for email
    public void setEmail(String email) { this.email = email; } // Setter for email

    public String getPassword() { return password; } // Getter for password
    public void setPassword(String password) { this.password = password; } // Setter for password

    public String getPhoneNumber() { return phoneNumber; } // Getter for phone number
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; } // Setter for phone number
}

