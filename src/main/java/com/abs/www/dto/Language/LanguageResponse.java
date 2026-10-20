package com.abs.www.dto.Language;

public class LanguageResponse {
	private Long languageId;
	private String name;
	public  LanguageResponse(Long languageId,String name) {
		this.languageId=languageId;
		this.name=name;
	}
	public Long getLanguageId() {
		return languageId;
	}
	public String getName() {
		return name;
	}
}
