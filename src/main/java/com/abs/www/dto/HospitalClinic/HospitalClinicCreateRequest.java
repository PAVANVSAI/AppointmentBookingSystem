package com.abs.www.dto.HospitalClinic;



public class HospitalClinicCreateRequest {
	private String name;
	private String address;
	private String phone;
	private String location;
	private String type;
	public void setName(String name) {
		this.name=name;
	}
	public void setAddress(String address) {
		this.address=address;
	}
	public void setPhone(String phone) {
		this.phone=phone;
	}
	public void setLocation(String location) {
		this.location=location;
	}
	public void type(String type) {
		this.type=type;
	}
	public String getName() {
		return name;
	}
	public String getPhone() {
		return phone;
	}
	public String getLocation() {
		return location;
	}
	public String getType() {
		return type;
	}
	public String getAddress() {
		return address;
	}
}
