package com.abs.www.dto;

import com.abs.www.dto.patient.PatientRegisterRequest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegistrationRequest(
	@NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    String email,
    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters long")
    String password,
    @NotNull
    @Valid
    PatientRegisterRequest patientDetails
	) {} 
