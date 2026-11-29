package com.abs.www.dto.DoctorAvailability;
import java.time.LocalDate;
import java.time.LocalTime;


import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

public record AvailabilityUpdateRequest(
	@NotNull(message="Date is required!")
	@FutureOrPresent(message="Date must be today or later!")
	LocalDate date,
	@NotNull(message="StartTime is required!")
	LocalTime startTime,
	@NotNull(message="EndTime is required!")
	LocalTime endTime
) {}
