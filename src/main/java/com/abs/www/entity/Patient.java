package com.abs.www.Entity;
import java.time.LocalDate;
import java.time.OffsetDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;


@Entity
@Table(name="patient",schema="abs")
public class Patient {
	@OneToOne
	@JoinColumn(name="user_id",unique=true)
	private User user;
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="patient_id")
	private Long patientId;
	private String name;
	@Column(name="phone",nullable=false)
	private String phone;
	@Column(name="date_of_birth",nullable=false)
	private LocalDate dateOfBirth;
	@Column(name="gender",nullable=false)
	private String gender;
	@Column(name="address")
	private String address;
	@Column(name="emergency_contact")
	private String emergencyContact;
	@Column(name="blood_group")
	private String bloodGroup;
	@Column(name="status",nullable=false)
	private String status;
	@Column(name="created_at",nullable=false)
	private OffsetDateTime createdAt;
	public void setName(String name) {
		this.name=name;
	}
	public void setPhone(String phone) {
		this.phone=phone;
	}
	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth=dateOfBirth;
	}
	public void setGender(String gender) {
		this.gender=gender;
	}
	public void setAddress(String address) {
		this.address=address;
	}
	public void setEmergencyContact(String emergencyContact) {
		this.emergencyContact=emergencyContact;
	} 
	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup=bloodGroup;
	}
	public void setStatus(String status) {
		this.status=status;
	}
	public void setCreatedAt(OffsetDateTime createdAt) {
		this.createdAt=createdAt;
	}
	public void setUser(User user) {
		this.user=user;
	}
	public Long getPatientId() {
		return patientId;
	}
	public String getName() {
		return name;
	}
	public String getPhone() {
		return phone;
	}
	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}
	public String getGender() {
		return gender;
	}
	public String getAddress() {
		return address;
	}
	public String getEmergencyContact() {
		return emergencyContact;
	}
	public String getBloodGroup() {
		return bloodGroup;
	}
	public String getStatus() {
		return status;
	}
	public User getUser() {
		return user;
	}
	public OffsetDateTime getCreatedAt() {
		return createdAt;
	}
}
