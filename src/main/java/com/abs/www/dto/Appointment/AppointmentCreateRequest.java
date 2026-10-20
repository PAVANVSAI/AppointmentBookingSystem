package com.abs.www.dto.Appointment;

public class AppointmentCreateRequest {
	private Long availabilityId;
	public void setAvailabilityId(Long availabilityId) {
		this.availabilityId=availabilityId;
	}
	public Long getAvailabilityId() {
		return availabilityId;
	}
}
