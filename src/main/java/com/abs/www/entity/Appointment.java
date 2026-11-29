package com.abs.www.Entity;
import java.time.LocalDateTime ;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
	@Enumerated(EnumType.STRING)
	@Column(name="status",nullable=false)
	private AppointmentStatus status;
	@Column(name="booking_date_time",nullable=false)
	private LocalDateTime  bookingDateTime;
	@Column(name="cancellation_reason")
	private String cancellationReason;
	public void setPatientId(Long patientId) {
		this.patientId=patientId;
	}
	public void setAvailabilityId(Long availabilityId) {
		this.availabilityId=availabilityId;
	}
	public void setStatus(AppointmentStatus status) {
		this.status=status;
	}
	public void setBookingDateTime(LocalDateTime  bookingDateTime) {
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
	public AppointmentStatus getStatus() {
		return status;
	}
	public LocalDateTime  getBookingDateTime() {
		return bookingDateTime;
	}
	public String getCancellationReason() {
		return cancellationReason;
	}
}
