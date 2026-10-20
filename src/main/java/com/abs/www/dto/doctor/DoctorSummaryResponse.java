package com.abs.www.dto.doctor;

import java.math.BigDecimal;

public class DoctorSummaryResponse {
	private Long doctorId;
	private String name;
	private String qualification;
	private Long experience;
	private BigDecimal consultationFee;
	public DoctorSummaryResponse(Long doctorId,String name,String qualification,Long experience,String registrationNo,BigDecimal consultationFee,String status) {
		this.doctorId=doctorId;
		this.name=name;
		this.qualification=qualification;
		this.experience=experience;
		this.consultationFee=consultationFee;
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
	public BigDecimal getConsultationFee() {
		return consultationFee;
	}
}
