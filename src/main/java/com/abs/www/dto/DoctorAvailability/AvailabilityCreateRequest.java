package com.abs.www.dto.DoctorAvailability;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
public record AvailabilityCreateRequest (
	@NotNull(message="Date is required!")
	@FutureOrPresent(message="Date must be today or later!")
	LocalDate date,
	@NotNull(message="StartTime is required!")
	LocalTime startTime,
	@NotNull(message="EndTime is required!")
	LocalTime endTime
) {
	 @AssertTrue(message = "Start time must be strictly before end time")
	    public boolean isValidTimeRange() {
	        if (startTime == null || endTime == null) {
	            return true;
	        }
	        return startTime.isBefore(endTime);
	    }
}
