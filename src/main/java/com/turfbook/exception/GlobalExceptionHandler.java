package com.turfbook.exception;

import java.time.LocalDateTime; // Used for adding timestamps in error responses (in commented code)
import java.util.HashMap; // Used to create a map structure for detailed error responses (in commented code)
import java.util.Map; // Interface for key-value pairs (used in commented section)

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus; // Provides HTTP status codes like 404, 500, etc.
import org.springframework.http.ResponseEntity; // Used to build and return HTTP responses
import org.springframework.web.bind.annotation.*; // Imports annotations like @ControllerAdvice and @ExceptionHandler

/**
 * Centralized exception handler for consistent API error responses.
 * This class ensures all exceptions across controllers are handled in one place.
 */
@ControllerAdvice // Marks this class as a global exception handler for all controllers
public class GlobalExceptionHandler {

    // Handles UserAlreadyExistsException — triggered when a user registers with an existing email
//    @ExceptionHandler(UserAlreadyExistsException.class) // Maps this method to handle UserAlreadyExistsException
//    public ResponseEntity<String> handleUserAlreadyExists(UserAlreadyExistsException ex) {
//        // Returns HTTP 409 (Conflict) with the exception message as the response body
//        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
//    }

    // Handles any other general exceptions not specifically caught elsewhere
    @ExceptionHandler(Exception.class) // Maps this method to handle all generic exceptions
    public ResponseEntity<String> handleGeneric(Exception ex) {
        // Returns HTTP 500 (Internal Server Error) with a message describing the issue
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                             .body("Internal server error: " + ex.getMessage());
    }

    // Handles OwnerAlreadyExistsException — triggered when a turf owner already exists
    @ExceptionHandler(OwnerAlreadyExistsException.class) // Maps this method to handle OwnerAlreadyExistsException
    public ResponseEntity<String> handleOwnerAlreadyExists(OwnerAlreadyExistsException ex) {
        // Returns HTTP 409 (Conflict) with the exception message as the response body
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }
    
    @ExceptionHandler(PendingOwnerNotFoundException.class)
    public ResponseEntity<String> handlePendingOwnerNotFound(PendingOwnerNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

 // 2) DB unique constraint or other integrity issues
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> handleDataIntegrity(DataIntegrityViolationException ex) {
        Map<String, Object> error = new HashMap<>();
        error.put("status", HttpStatus.BAD_REQUEST.value());
        error.put("error", "Data Integrity Violation");

        // Try to detect duplicate email specifically
        String msg = ex.getMostSpecificCause() != null ? ex.getMostSpecificCause().getMessage() : ex.getMessage();
        if (msg != null && msg.contains("Duplicate entry")) {
            error.put("message", "Email already registered.");
        } else {
            error.put("message", "Invalid or conflicting data.");
        }

        error.put("timestamp", LocalDateTime.now());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(InvalidTimeException.class)
    public ResponseEntity<?> handleInvalidTimeException(InvalidTimeException ex) {
        return ResponseEntity.status(400).body(ex.getMessage());
    }
    
	
    // 🎯 Alternate, more detailed JSON error response examples (currently commented out)
    // These provide richer error info such as status, message, and timestamp.

    // Handles UserAlreadyExistsException with detailed JSON response
    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<Map<String, Object>> handleUserAlreadyExists(UserAlreadyExistsException ex) {
        Map<String, Object> error = new HashMap<>();
        error.put("status", HttpStatus.CONFLICT.value());
        error.put("error", "User Already Exists");
        error.put("message", ex.getMessage());
        error.put("timestamp", LocalDateTime.now());
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

//
//    // Handles unexpected global exceptions with detailed JSON response
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<Map<String, Object>> handleGlobalException(Exception ex) {
//        Map<String, Object> error = new HashMap<>(); // Create a map for error info
//        error.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value()); // Add status code
//        error.put("error", "Internal Server Error"); // Add error title
//        error.put("message", ex.getMessage()); // Add exception message
//        error.put("timestamp", LocalDateTime.now()); // Add current timestamp
//        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR); // Return structured error response
//    }
}

