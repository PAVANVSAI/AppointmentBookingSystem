package com.abs.www.dto.doctor;

import java.math.BigDecimal;

public class DoctorResponse {
	private Long doctorId;
	private String name;
	private String qualification;
	private Long experience;
	private String registrationNo;
	private BigDecimal consultationFee;
	private String status;
	public DoctorResponse(Long doctorId,String name,String qualification,Long experience,String registrationNo,BigDecimal consultationFee,String status) {
		this.doctorId=doctorId;
		this.name=name;
		this.qualification=qualification;
		this.experience=experience;
		this.registrationNo=registrationNo;
		this.consultationFee=consultationFee;
		this.status=status;
	}
	public Long getDoctorId() {
		return doctorId;
	}
	public String getName() {
		return this.name;
	}
	public String getQualification() {
		return qualification;
	}
	public Long getExperience() {
		return experience;
	}
	public String getRegistrationNo() {
		return registrationNo;
	}
	public BigDecimal getConsultationFee() {
		return consultationFee;
	}
	public String getStatus() {
		return status;
	}
}
