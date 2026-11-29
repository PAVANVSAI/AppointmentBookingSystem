package com.abs.www.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.abs.www.Entity.Patient;
import com.abs.www.Repository.PatientRepository;

@Service
public class PatientService {
	private final PatientRepository pr;
	public PatientService(PatientRepository pr) {
		this.pr=pr;
	}
	public Optional<Patient> findByEmail(String email) {
		return pr.findByUser_Email(email);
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
