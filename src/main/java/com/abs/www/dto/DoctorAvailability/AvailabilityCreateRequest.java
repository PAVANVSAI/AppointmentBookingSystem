package com.abs.www.dto.DoctorAvailability;

import java.time.OffsetDateTime;
import jakarta.validation.constraints.*;
public class AvailabilityCreateRequest {
	@FutureOrPresent(message="Date must be today or later!")
	private OffsetDateTime date;
	@AssertTrue(message = "Start time must be before end time")
	private OffsetDateTime startTime;
	private OffsetDateTime endTime;
	public void setDate(OffsetDateTime date) {
		this.date=date;
	}
	public void setStartTime(OffsetDateTime startTime) {
		this.startTime=startTime;
	}
	public void setEndTime(OffsetDateTime endTime) {
		this.endTime=endTime;
	}
	public OffsetDateTime getDate() {
		return date;
	}
	public OffsetDateTime getStartTime() {
		return startTime;
	}
	public OffsetDateTime getEndTime() {
		return endTime;
	}
}
