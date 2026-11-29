package com.abs.www.Entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="User",schema="abs")
public class User {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="user_id")
	private Integer userId;
	@Column(name="email",unique=true,nullable=false)
	private String email;
	@Column(name="password",nullable=false)
	private String password;
	@Enumerated(EnumType.STRING)
	@Column(name="role",nullable=false)
	private Role role;
	@Column(name="enabled")
	private Boolean enabled =true;
	public Integer getUserId() {
		return userId;
	}
	public String getEmail() {
		return email;
	}
	public String getPassword() {
		return password;
	}
	public Role getRole() {
		return role;
	}
	public Boolean getEnabled() {
		return enabled;
	}
	public void setEmail(String email) {
		this.email=email;
	}
	public void setPassword(String password) {
		this.password=password;
	}
	public void setRole(Role role) {
		this.role=role;
	}
	public void setEnabled(Boolean enabled) {
		this.enabled=enabled;
	}
}
