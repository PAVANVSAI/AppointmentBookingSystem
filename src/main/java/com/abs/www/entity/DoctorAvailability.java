package com.abs.www.entity;
import java.time.OffsetDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="doctor_availability",schema="abs")
public class DoctorAvailability {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long availabilityId;
	@Column(name="doctor_id",nullable=false)
	private Long doctorId;
	@Column(name="date",nullable=false)
	private OffsetDateTime date;
	@Column(name="start_time",nullable=false)
	private OffsetDateTime startTime;
	@Column(name="end_time",nullable=false)
	private OffsetDateTime endTime;
	@Column(name="status",nullable=false)
	private String status;
	public void setDoctorId(Long doctorId) {
		this.doctorId=doctorId;
	}
	public void setDate(OffsetDateTime date) {
		this.date=date;
	}
	public void setStartTime(OffsetDateTime startTime) {
		this.startTime=startTime;
	}
	public void setEndTime(OffsetDateTime endTime) {
		this.endTime=endTime;
	}
	public void setStatus(String status) {
		this.status=status;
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
