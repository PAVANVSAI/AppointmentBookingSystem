package com.abs.www.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abs.www.Entity.Patient;
import com.abs.www.Exception.ResourceNotFoundException;
import com.abs.www.Service.PatientService;
@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {
	private String getCurrentUserEmail() {
		Authentication authentication =SecurityContextHolder.getContext().getAuthentication();
		return authentication.getName();
	}
	private final PatientService ps;
	public PatientController(PatientService ps) {
		this.ps=ps;
	}
	@GetMapping("/me")
	public ResponseEntity<Patient> getPatient() {
		Patient p=ps.findByEmail(getCurrentUserEmail()).orElseThrow(() -> new ResourceNotFoundException("Patient Not Found!"));
		return ResponseEntity.ok(p);
	}
	@GetMapping("/{id}")
	public ResponseEntity <Patient> getProfile(@PathVariable Long id) {
		Patient p=ps.getPatientById(id);
		return ResponseEntity.ok(p);
	}
	@PutMapping("/me")
	public ResponseEntity<Patient> updatePatient(@RequestBody Patient p) {
		Patient exisistingPatient=ps.findByEmail(getCurrentUserEmail()).orElseThrow(() -> new ResourceNotFoundException("Patient Not Found!"));
		exisistingPatient.setName(p.getName());
		exisistingPatient.setEmergencyContact(p.getEmergencyContact());
		exisistingPatient.setAddress(p.getAddress());
		exisistingPatient.setBloodGroup(p.getBloodGroup());
		exisistingPatient.setDateOfBirth(p.getDateOfBirth());
		exisistingPatient.setGender(p.getGender());
		exisistingPatient.setPhone(p.getPhone()); 
		return ResponseEntity.ok(ps.createPatient(exisistingPatient));
	}
	
}
