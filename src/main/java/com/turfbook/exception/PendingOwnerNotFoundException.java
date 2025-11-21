package com.turfbook.exception;

//Exception for pending owner not found
public class PendingOwnerNotFoundException extends RuntimeException {

 public PendingOwnerNotFoundException(String message) {
     super(message);
 }
}
