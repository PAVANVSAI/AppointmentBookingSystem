package com.abs.www.dto.HospitalClinic;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record HospitalClinicUpdateRequest(
		@NotBlank(message="Name is required!")
		String name,
		@NotBlank(message="Address is required!")
		String address,
		@NotBlank(message="Phone is required!")
		@Pattern(regexp = "^[6-9]\\d{9}$", message = "Phone number must be a valid 10-digit Indian mobile number.")
		String phone,
		@NotBlank(message="Location is required!")
		String location,
		@NotBlank(message="Type is required!")
		String type
	) {}
