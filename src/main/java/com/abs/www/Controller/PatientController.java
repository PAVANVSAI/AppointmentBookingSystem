package com.abs.www.Controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abs.www.Service.PatientService;
import com.abs.www.entity.Patient;
@RestController
@RequestMapping("/api/v1/patients/me")
public class PatientController {
	private final PatientService ps;
	public PatientController(PatientService ps) {
		this.ps=ps;
	}
	@GetMapping("/{id}")
	public ResponseEntity <Patient> getProfile(@PathVariable Long id) {
		Patient p=ps.getPatientById(id);
		return ResponseEntity.ok(p);
	}
	@PutMapping("/{id}")
	public Patient updatePatient(@PathVariable Long id,@RequestBody Patient p) {
		Patient exisistingPatient=ps.getPatientById(id);
		if(exisistingPatient==null) {
			return null;
		}
		exisistingPatient.setName(p.getName());
		exisistingPatient.setEmail(p.getEmail());
		exisistingPatient.setEmergencyContact(p.getEmergencyContact());
		exisistingPatient.setAddress(p.getAddress());
		exisistingPatient.setBloodGroup(p.getBloodGroup());
		exisistingPatient.setDateOfBirth(p.getDateOfBirth());
		exisistingPatient.setGender(p.getGender());
		exisistingPatient.setPhone(p.getPhone());
		return ps.createPatient(exisistingPatient); 
	}
	
}
