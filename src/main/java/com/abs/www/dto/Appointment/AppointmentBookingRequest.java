package com.abs.www.dto.Appointment;

import jakarta.validation.constraints.NotNull;

public record AppointmentBookingRequest(
		@NotNull(message="AvailabilityId is Required!")
		Long availabilityId
) {}
