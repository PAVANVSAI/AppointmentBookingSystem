package com.abs.www.dto.doctor;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class DoctorUpdateRequest {
	private String name;
	private String phone;
	private String qualification;
	@Positive(message="Enter value >0 !")
	private Long experience;
	@Positive(message="Enter value >0 !")
	private BigDecimal consultationFee;
	@NotNull(message="HospitalId is required!")
	private Long hospitalId;
	@NotNull(message="SpecializationId is required!")
	private Long specializationId;
	public void setName(String name) {
		this.name=name;
	}
	public void setPhone(String phone) {
		this.phone=phone;
	}
	public void setQualification(String qualification) {
		this.qualification=qualification;
	}
	public void setExperience(Long experience) {
		this.experience=experience;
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
	public String getName() {
		return name;
	}
	public String getPhone() {
		return phone;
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
	public Long getHospitalId() {
		return hospitalId;
	}
	public Long getSpecializationId() {
		return specializationId;
	}
}
