package com.turfbook.exception;

//Custom exception class that indicates an owner already exists in the system
public class OwnerAlreadyExistsException extends RuntimeException { // Extends RuntimeException to make it an unchecked exception
 
 // Constructor that takes a custom error message and passes it to the parent RuntimeException class
 public OwnerAlreadyExistsException(String message) {
     super(message); // Calls the parent class constructor with the provided message
 }
}