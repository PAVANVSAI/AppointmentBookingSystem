package com.abs.www.Service;

import java.util.List;

import com.abs.www.Repository.PatientRepository;
import com.abs.www.entity.Patient;

public class PatientService {
	private final PatientRepository pr;
	public PatientService(PatientRepository pr) {
		this.pr=pr;
	}
	public List<Patient> getAllPatient() {
		return pr.findAll();
	}
	public Patient getPatientById(Long id) {
		return pr.findById(id).orElse(null);
	}
	public Patient createPatient(Patient a) {
		return pr.save(a);
	}
	public void deletePatient(Long id) {
		pr.deleteById(id);
	}
}
