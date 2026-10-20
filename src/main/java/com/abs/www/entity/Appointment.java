package com.abs.www.entity;
import java.time.OffsetDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="appointment",schema="abs")
public class Appointment {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long appointmentId;
	@Column(name="patient_id",nullable=false)
	private Long patientId;
	@Column(name="availability_id",nullable=false)
	private Long availabilityId;
	@Column(name="status",nullable=false)
	private String status;
	@Column(name="booking_date_time",nullable=false)
	private OffsetDateTime bookingDateTime;
	@Column(name="cancellation_reason",nullable=false)
	private String cancellationReason;
	public void setPatientId(Long patientId) {
		this.patientId=patientId;
	}
	public void setAvailabilityId(Long availabilityId) {
		this.availabilityId=availabilityId;
	}
	public void setStatus(String status) {
		this.status=status;
	}
	public void setBookingDateTime(OffsetDateTime bookingDateTime) {
		this.bookingDateTime=bookingDateTime;
	}
	public void setCancellationReason(String cancellationReason) {
		this.cancellationReason=cancellationReason;
	}
	public Long getAppointmentId() {
		return appointmentId;
	}
	public Long getPatientId() {
		return patientId;
	}
	public Long getAvailabilityId() {
		return availabilityId;
	}
	public String getStatus() {
		return status;
	}
	public OffsetDateTime getBookingDateTime() {
		return bookingDateTime;
	}
	public String getCancellationReason() {
		return cancellationReason;
	}
}
