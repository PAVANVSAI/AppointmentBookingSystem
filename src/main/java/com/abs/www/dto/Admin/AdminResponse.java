package com.abs.www.dto.Admin;



public class AdminResponse {
	private Long adminId;
	private String name;
	private String email;
	private String phone;
	private String password;
	private String status;
	public void setName(Long adminId,String name,String email,String phone,String password,String status) {
		this.adminId=adminId;
		this.name=name;
		this.email=email;
		this.phone=phone;
		this.password=password;
		this.status=status;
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
}

