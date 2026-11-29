package com.abs.www.dto.patient;

import java.time.LocalDate;

import com.abs.www.Entity.User;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public record PatientUpdateRequest(
	    User user,
	    Integer patientId,
	    
	    @NotBlank(message = "Patient name is required")
	    String name,
	    
	    @NotBlank(message = "Email is required")
	    @Email(message = "Please provide a valid email address")
	    String email,
	    
	    @NotBlank(message = "Phone number is required")
	    @Size(min = 10, max = 15, message = "Phone number must be between 10 and 15 digits")
	    String phone,
	    
	    @NotBlank(message = "Password is required")
	    @Size(min = 6, message = "Password must be at least 6 characters long")
	    String password,
	    
	    @NotNull(message = "Date of birth is required")
	    LocalDate dateOfBirth,
	    
	    @NotBlank(message = "Gender is required")
	    String gender,
	    
	    String address,
	    String emergencyContact,
	    String bloodGroup,
	    String status,
	    LocalDate createdAt
	) {}

