package com.abs.www.dto.Specialization;

public class SpecializationUpdateRequest {
	private String name;
	private String description;
	public void setName(String name) {
		this.name=name;
	}
	public void setDescription(String description) {
		this.description=description;
	}
	
	public String setName() {
		return name;
	}
	public String getDescription() {
		return description;
	}
}
