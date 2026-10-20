package com.abs.www.dto.doctor;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class DoctorCreateRequest {
	private String name;
	@NotNull(message="Email is required!")
	@Email(message="Enter a valid email!")
	private String email;
	@NotNull(message="Phone is required!")
	@Pattern(
			regexp="^[6-9][0-9]{9}$",
			message="Enter a valid phone number!"
			)
	private String phone;
	private String initialPassword;
	private String qualification;
	@Positive(message="Enter value > 0!")
	private Long experience;
	private String registrationNo;
	@Positive(message="Enter fee >0!")
	private BigDecimal consultationFee;
	@NotNull(message="HospitalId is required!")
	private Long hospitalId;
	@NotNull(message="SpecializationId is required!")
	private Long specializationId;
	private Long languageId;
	public void setName(String name) {
		this.name=name;
	}
	public void setEmail(String email) {
		this.email=email;
	}
	public void setPhone(String phone) {
		this.phone=phone;
	}
	public void setPassword(String initialPassword) {
		this.initialPassword=initialPassword;
	}
	public void setQualification(String qualification) {
		this.qualification=qualification;
	}
	public void setExperience(Long experience) {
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
	public void setLanguageId(Long languageId) {
		this.languageId=languageId;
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
		return initialPassword;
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
	public Long getHospitalId() {
		return hospitalId;
	}
	public Long getSpecializationId() {
		return specializationId;
	}
	public Long getLanguageId() {
		return languageId;
	}
	
}
