package com.abs.www.dto.Appointment;

import jakarta.validation.constraints.NotBlank;

public record AppointmentCancelRequest (
	@NotBlank(message="Cancellation Reason is Required!")
	String cancellationReason
) {}