package com.abs.www.dto.DoctorLanguage;

public class DoctorLanguageResponse {
	private Long languageId;
	private String languageName;
	public  DoctorLanguageResponse(Long languageId,String languageName) {
		this.languageId=languageId;
		this.languageName=languageName;
	}
	public Long getLanguageId() {
		return languageId;
	}
	public String getLanguageName() {
		return languageName;
	}
}
