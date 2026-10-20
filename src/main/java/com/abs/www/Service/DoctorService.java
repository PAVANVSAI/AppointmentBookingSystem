package com.abs.www.Service;

import java.util.List;

import com.abs.www.Repository.DoctorRepository;
import com.abs.www.entity.Doctor;

public class DoctorService {
	private final DoctorRepository dr;
	public DoctorService(DoctorRepository dr) {
		this.dr=dr;
	}
	public List<Doctor> getAllDoctor() {
		return dr.findAll();
	}
	public Doctor getByDoctorId(Long id) {
		return dr.findById(id).orElse(null);
	}
	public Doctor createDoctor(Doctor a) {
		return dr.save(a);
	}
	public void deleteDoctor(Long id) {
		dr.deleteById(id);
	}
}
