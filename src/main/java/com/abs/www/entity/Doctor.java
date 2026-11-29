package com.abs.www.Entity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

import jakarta.persistence.*;

@Entity
@Table(name="doctor",schema="abs")
public class Doctor {
	@OneToOne
	@JoinColumn(name="user_id",unique=true)
	private User user;
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="doctor_id")
	private Long doctorId;
	private String name;
	@Column(name="phone",nullable=false)
	private String phone;
	@Column(name="qualification",nullable=false)
	private String qualification;
	@Column(name="experience",nullable=false)
	private Integer experience;
	@Column(name="registration_no",nullable=false,unique=true)
	private String registrationNo;
	@Column(name="consultation_fee",nullable=false,precision=10,scale=2)
	private BigDecimal consultationFee;
	@Column(name="hospital_id",nullable=false)
	private Long hospitalId;
	@Column(name="specialization_id",nullable=false)
	private Long specializationId;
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
	public void setQualification(String qualification) {
		this.qualification=qualification;
	}
	public void setExperience(Integer experience) {
		this.experience=experience;
	}
	public void setRegistrationNo(String registrationNo) {
		this.registrationNo=registrationNo;
	}
	public void setConsultationFee(BigDecimal consultationFee) {
		this.consultationFee=consultationFee;
	}
	public void setHospitalId(Long hospitalId) {
		this.hospitalId=hospitalId;
	}
	public void setSpecializationId(Long specializationId) {
		this.specializationId=specializationId;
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
	public String getName() {
		return name;
	}
	public String getPhone() {
		return phone;
	}
	public String getQualification() {
		return qualification;
	}
	public Integer getExperience() {
		return experience;
	}
	public String getRegistrationNo() {
		return registrationNo;
	}
	public BigDecimal getConsultationFee() {
		return consultationFee;
	}
	public Long getHospitalId() {
		return hospitalId;
	}
	public Long getSpecializationId() {
		return specializationId;
	}
	public String getStatus() {
		return status;
	}
	public OffsetDateTime getCreatedAt() {
		return createdAt;
	}
	public User getUser() {
		return user;
	}
	public Long getDoctorId() {
		return doctorId;
	}
}
