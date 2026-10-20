package com.abs.www.dto.Appointment;

import java.time.OffsetDateTime;

import com.abs.www.dto.doctor.DoctorSummaryResponse;

public class AppointmentSummaryResponse {
	private Long appointmentId;
	private Long patientId;
	private DoctorSummaryResponse dsr;
	private String hospital;
	private String status;
	private OffsetDateTime date;
	private OffsetDateTime startTime;
	public  AppointmentSummaryResponse(Long appointmentId,Long patientId,DoctorSummaryResponse dsr,String hospital,String status,OffsetDateTime date,OffsetDateTime startTime,OffsetDateTime endTime,OffsetDateTime bookingDateTime,String paymentStatus) {
		this.patientId=patientId;
		this.appointmentId=appointmentId;
		this.dsr=dsr;
		this.hospital=hospital;
		this.date=date;
		this.startTime=startTime;
		this.status=status;
	}
	public Long getAppointmentId() {
		return appointmentId;
	}
	public Long getPatientId() {
		return patientId;
	}
	public String getHospital() {
		return hospital;
	}
	public DoctorSummaryResponse getDoctorSummary() {
		return dsr;
	}
	public String getStatus() {
		return status;
	}
	public OffsetDateTime getDate() {
		return date;
	}
	public OffsetDateTime getStartTime() {
		return startTime;
	}
	
}
