package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.exeption.AlreadyExitEmail;
import com.example.demo.exeption.InvalidDivision;
import com.example.demo.exeption.InvalidMob;
import com.example.demo.exeption.InvalidPass;
import com.example.demo.exeption.InvalidRole;
import com.example.demo.exeption.InvalidUser;
import com.example.demo.exeption.NotDuplicateId;

@RestControllerAdvice
public class GlobalExeption {

  @ExceptionHandler(NotDuplicateId.class)
  public ResponseEntity<?> NotDuplicateId(NotDuplicateId e){
	return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(e.getMessage());
	  
  }
  
  @ExceptionHandler(InvalidMob.class)
  public ResponseEntity<?> InvalidMob(InvalidMob e){
	  return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(e.getMessage());
  }
  
  @ExceptionHandler(AlreadyExitEmail.class)
  public ResponseEntity<?> AlreadyExitEmail(AlreadyExitEmail e){
	  return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(e.getMessage());
  }
  
  @ExceptionHandler(InvalidPass.class)
  public ResponseEntity<?> InvalidPass(InvalidPass e){
	  return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(e.getMessage());
  }
  
  @ExceptionHandler(InvalidUser.class)
  public ResponseEntity<?> InvalidUser(InvalidUser e){
	return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(e.getMessage());  
  }
  
  @ExceptionHandler(InvalidRole.class)
  public ResponseEntity<?> InvalidRole(InvalidRole e){
	  return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(e.getMessage());
  }
  
  @ExceptionHandler(InvalidDivision.class)
  public ResponseEntity<?> InvalidDivision(InvalidDivision e){
	  
	  return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(e.getMessage());
  }
	
}
