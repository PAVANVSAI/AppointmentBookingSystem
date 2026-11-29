package com.abs.www.Entity;
import java.time.OffsetDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="admin",schema="abs")
public class Admin {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="admin_id")
	private Long adminId;
	private String name;
	@Column(name="email",nullable=false)
	private String email;
	@Column(name="phone",nullable=false)
	private String phone;
	@Column(name="password",nullable=false)
	private String password;
	@Column(name="status",nullable=false)
	private String status;
	@Column(name="created_at",nullable=false)
	private OffsetDateTime createdAt;
	public void setName(String name) {
		this.name=name;
	}
	public void setEmail(String email) {
		this.email=email;
	}
	public void setPhone(String phone) {
		this.phone=phone;
	}
	public void setPassword(String password) {
		this.password=password;
	}
	public void setStatus(String status) {
		this.status=status;
	}
	public void createdAt(OffsetDateTime createdAt) {
		this.createdAt=createdAt;
	}
	public Long getAdminId() {
		return adminId;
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
		return password;
	}
	public String getStatus() {
		return status;
	}
	public OffsetDateTime createdAt() {
		return createdAt;
	}
}
