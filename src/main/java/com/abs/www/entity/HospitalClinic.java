package com.abs.www.Entity;
import jakarta.persistence.*;
@Entity
@Table(name="hospital_clinic",schema="abs")
public class HospitalClinic {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long hospitalId;
	private String name;
	@Column(name="address",nullable=false)
	private String address;
	@Column(name="phone",nullable=false)
	private String phone;
	@Column(name="location",nullable=false)
	private String location;
	@Column(name="type",nullable=false)
	private String type;
	@Column(name="status",nullable=false)
	private String status;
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
	public void setType(String type) {
		this.type=type;
	}
	public void setStatus(String status) {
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
