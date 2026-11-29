package com.abs.www.dto.doctor;

import java.math.BigDecimal;

import com.abs.www.Entity.Doctor;

public record DoctorResponse(
	Long doctorId,
	String name,
	String phone,
	String qualification,
	Integer experience,
	String registrationNo,
	BigDecimal consultationFee,
	String status,
	Long hospitalId,
	Long specializationId
	) {
	public DoctorResponse(Doctor doctor) {
		this (
				doctor.getDoctorId(),
				doctor.getName(),
				doctor.getPhone(),
				doctor.getQualification(),
				doctor.getExperience(),
				doctor.getRegistrationNo(),
				doctor.getConsultationFee(),
				doctor.getStatus(),
				doctor.getHospitalId(),
				doctor.getSpecializationId()
			);
	}
}
