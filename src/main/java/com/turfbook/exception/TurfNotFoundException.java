package com.turfbook.exception;

//When turf with given ID is not found
public class TurfNotFoundException extends RuntimeException {
 public TurfNotFoundException(String message) {
     super(message);
 }
}