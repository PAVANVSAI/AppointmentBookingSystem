package com.abs.www.entity;
import java.time.OffsetDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="patient",schema="abs")
public class Patient {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long patientId;
	private String name;
	@Column(name="email",nullable=false,unique=true)
	private String email;
	@Column(name="phone",nullable=false)
	private String phone;
	@Column(name="password",nullable=false,unique=true)
	private String password;
	@Column(name="date_of_birth",nullable=false)
	private OffsetDateTime dateOfBirth;
	@Column(name="gender",nullable=false)
	private String gender;
	@Column(name="address",nullable=false,unique=true)
	private String address;
	@Column(name="emergency_contact",nullable=false,precision=10,scale=2)
	private String emergencyContact;
	@Column(name="blood_group",nullable=false)
	private String bloodGroup;
	@Column(name="status",nullable=false)
	private String status;
	@Column(name="created_at",nullable=false)
	private OffsetDateTime createdAt;
	public void setName(String name) {
		this.name=name;
	}
	public void setEmail(String email) {
		this.email=email;
	}
	public void setPhone(String phone) {
		this.phone=phone;
	}
	public void setPassword(String password) {
		this.password=password;
	}
	public void setDateOfBirth(OffsetDateTime dateOfBirth) {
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
	public Long getPatientId() {
		return patientId;
	}
	public String getName() {
		return name;
	}
	public String getEmail() {
		return email;
	}
	public String getPhone() {
		return phone;
	}
	public String getPassword() {
		return password;
	}
	public OffsetDateTime getDateOfBirth() {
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
	public OffsetDateTime getCreatedAt() {
		return createdAt;
	}
}
