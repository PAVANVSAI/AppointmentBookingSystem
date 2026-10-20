package com.abs.www.dto.HospitalClinic;



public class HospitalClinicResponse {
	private Long hospitalId;
	private String name;
	private String address;
	private String phone;
	private String location;
	private String type;
	private String status;
	public void setName(Long hospitalId,String name,String address,String phone,String location,String type,String status) {
		this.name=name;
		this.hospitalId=hospitalId;
		this.location=location;
		this.phone=phone;
		this.address=address;
		this.type=type;
		this.status=status;
	}
	public Long getHospitalId() {
		return hospitalId;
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
	public String getStatus() {
		return status;
	}
}
