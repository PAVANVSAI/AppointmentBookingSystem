package com.abs.www.dto.DoctorAvailability;

import java.time.OffsetDateTime;

public class AvailabilityResponse {
	private Long availabilityId;
	private Long doctorId;
	private OffsetDateTime date;
	private OffsetDateTime startTime;
	private OffsetDateTime endTime;
	private String status;
	public AvailabilityResponse(Long availabilityId,Long doctorId,OffsetDateTime date,OffsetDateTime startTime,OffsetDateTime endTime) {
		this.availabilityId=availabilityId;
		this.doctorId=doctorId;
		this.date=date;
		this.startTime=startTime;
		this.endTime=endTime;
	}
	public Long getAvailabilityId() {
		return availabilityId;
	}
	public Long getDoctorId() {
		return doctorId;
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
	public String getStatus() {
		return status;
	}
}
