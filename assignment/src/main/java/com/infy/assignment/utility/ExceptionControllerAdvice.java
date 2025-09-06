package com.infy.assignment.utility;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ExceptionControllerAdvice {

   @ExceptionHandler(RewardException.class)
   public ResponseEntity<Object> handleRewardException(RewardException ex) {
       Map<String, Object> errorDetails = new HashMap<>();
       errorDetails.put("timestamp", LocalDateTime.now());
       errorDetails.put("message", ex.getMessage());
       errorDetails.put("status", HttpStatus.BAD_REQUEST.value());

       return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
   }

   @ExceptionHandler(Exception.class)
   public ResponseEntity<Object> handleGeneralException(Exception ex) {
       Map<String, Object> errorDetails = new HashMap<>();
       errorDetails.put("timestamp", LocalDateTime.now());
       errorDetails.put("message", "An unexpected error occurred");
       errorDetails.put("details", ex.getMessage());
       errorDetails.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());

       return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
   }
}