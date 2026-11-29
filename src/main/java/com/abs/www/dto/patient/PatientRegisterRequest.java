package com.abs.www.dto.patient;

import java.time.LocalDate;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PatientRegisterRequest(
	  

	    @NotBlank(message = "Patient name is required")
	    String name,
	   
	    @NotBlank(message = "Phone number is required")
	    @Size(min = 10, max = 15, message = "Phone number must be between 10 and 15 digits")
	    String phone,
	    
	    @NotNull(message = "Date of birth is required")
	    LocalDate dateOfBirth,
	    
	    @NotBlank(message = "Gender is required")
	    String gender,
	    String address,
	    String emergencyContact,
	    String bloodGroup
	) {}
