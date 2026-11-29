package com.abs.www.dto.doctor;
import java.math.BigDecimal;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record DoctorCreateRequest(
		@NotBlank(message="Name is required!")
	String name,
	@NotBlank(message="Email is required!")
	@Email(message="Enter a valid email!")
	String email,
	@NotBlank(message="Phone is required!")
	@Pattern(
			regexp="^[6-9][0-9]{9}$",
			message="Enter a valid phone number!"
			)
	String phone,
	@NotBlank(message="Password is required!")
	@Size(min=8,message="Password should be atleast 8 characters!")
	String initialPassword,
	@NotBlank(message="Qualification is required!")
	String qualification,
	@PositiveOrZero(message="Enter value > 0!")
	Integer experience,
	@NotBlank(message="RegistrationNo is required!")
	String registrationNo,
	@Positive(message="Enter fee >0!")
	BigDecimal consultationFee,
	@NotNull(message="HospitalId is required!")
	Long hospitalId,
	@NotNull(message="SpecializationId is required!")
	Long specializationId,
	Long languageId,
	String status
	) {}
