package com.abs.www.dto.doctor;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class DoctorProfileUpdateRequest {
	private String name;
	@NotNull(message="Phone is required!")
	@Pattern(
			regexp="^[6-9][0-9]{9}$",
			message="Enter a valid phone number!"
			)
	private String phone;
	private String qualification;
	@Positive(message="Enter value > 0!")
	private Long experience;
	@Positive(message="Enter fee >0!")
	private BigDecimal consultationFee;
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
}
