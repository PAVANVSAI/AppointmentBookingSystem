package com.abs.www.entity;
import jakarta.persistence.*;
@Entity
@Table(name="specialization",schema="abs")
public class Specialization {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long specializationId;
	private String name;
	@Column(name="description",nullable=false)
	private String description;
	public void setName(String name) {
		this.name=name;
	}
	public void setDescription(String description) {
		this.description=description;
	}
	public Long getSpecializationId() {
		return specializationId;
	}public String setName() {
		return name;
	}
	public String getDescription() {
		return description;
	}
}
