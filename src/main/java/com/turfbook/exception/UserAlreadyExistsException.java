package com.turfbook.exception; // Defines the package where this custom exception class is located

/**
 * Custom exception for duplicate registration scenarios.
 * Thrown when a user attempts to register with an email that already exists.
 */
public class UserAlreadyExistsException extends RuntimeException { // Extends RuntimeException, making it an unchecked exception

    // Constructor that accepts a custom error message
    public UserAlreadyExistsException(String message) {
        super(message); // Passes the error message to the parent RuntimeException class
    }
}
