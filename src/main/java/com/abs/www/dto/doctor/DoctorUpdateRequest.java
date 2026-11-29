package com.abs.www.dto.doctor;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record DoctorUpdateRequest(
	@NotBlank(message="Name is required!")
	String name,
	@NotBlank(message="Phone Number is required!")
	@Pattern(regexp="^[6-9]\\d{9}$",message="Invalid phone number. Must be a valid 10-digit Indian mobile number.")
	String phone,
	@NotBlank(message="Qualification is required!")
	String qualification,
	@NotNull(message="Experience is required!")
	@PositiveOrZero(message="Enter a valid experience!")
	Integer experience,
	@NotNull(message="ConsultationFee is required!")
	@Positive(message="Enter a valid ConsultationFee!")
	BigDecimal consultationFee
	) {}
