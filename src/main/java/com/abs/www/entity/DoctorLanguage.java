package com.abs.www.Entity;
import jakarta.persistence.*;
@Entity
@Table(name="doctor_language",schema="abs")
public class DoctorLanguage {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long doctorLanguageId;
	@Column(name="doctor_id",nullable=false)
	private Long doctorId;
	@Column(name="language_id",nullable=false)
	private Long languageId;
	public void setDoctorId(Long doctorId) {
		this.doctorId=doctorId;
	}
	public void setLanguageId(Long languageId) {
		this.languageId=languageId;
	}
	
	public Long getDoctorLanguageId() {
		return doctorLanguageId;
	}
	public Long getLanguageId() {
		return languageId;
	}
	public Long getDoctorId() {
		return doctorId;
	}
}
