package com.abs.www.Entity;
import java.time.LocalDate;
import java.time.LocalTime;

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
	private LocalDate  date;
	@Column(name="start_time",nullable=false)
	private LocalTime  startTime;
	@Column(name="end_time",nullable=false)
	private LocalTime  endTime;
	@Column(name="status",nullable=false)
	private String status;
	public void setDoctorId(Long doctorId) {
		this.doctorId=doctorId;
	}
	public void setDate(LocalDate  date) {
		this.date=date;
	}
	public void setStartTime(LocalTime  startTime) {
		this.startTime=startTime;
	}
	public void setEndTime(LocalTime  endTime) {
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
	public LocalDate  getDate() {
		return date;
	}
	public LocalTime  getStartTime() {
		return startTime;
	}
	public LocalTime  getEndTime() {
		return endTime;
	}
	public String getStatus() {
		return status;
	}
}
