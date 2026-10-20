package com.abs.www.entity;
import jakarta.persistence.*;
@Entity
@Table(name="language",schema="abs")
public class Language {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long languageId;
	private String name;
	public void setName(String name) {
		this.name=name;
	}
	public Long getLanguageId() {
		return languageId;
	}
	public String getName() {
		return name;
	}
}
