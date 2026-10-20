package com.abs.www.dto.Specialization;



public class SpecializationResponse {
	private Long specializationId;
	private String name;
	private String Status;
	private String description;
	public void setName(Long specializationId,String name,String Status,String description) {
		this.specializationId=specializationId;
		this.name=name;
		this.Status=Status;
		this.description=description;
	}
	public Long getSpecializationId() {
		return specializationId;
	}
	public String getName() {
		return name;
	}
	public String getStatus() {
		return Status;
	}
	public String getDescription() {
		return description;
	}
}
