package com.abs.www.Controller;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abs.www.Service.DoctorService;
import com.abs.www.entity.Doctor;
@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {
	private final DoctorService ds;
	public DoctorController(DoctorService ds) {
		this.ds=ds;
	}
	@GetMapping()
	public ResponseEntity <List<Doctor>> viewAll() {
		List<Doctor> d=ds.getAllDoctor();
		return ResponseEntity.ok(d);
	}
	@GetMapping("/{id}")
	public ResponseEntity <Doctor> viewDoctorProfile(@PathVariable Long id) {
		Doctor d=ds.getByDoctorId(id);
		return ResponseEntity.ok(d);
	}
	@PutMapping("/id")
	public Doctor updateProfile(@PathVariable Long id,@RequestBody Doctor d) {
		Doctor ed=ds.getByDoctorId(id);
		if(ed==null) {
			return null;
		}
		ed.setName(d.getName());
		ed.setPassword(d.getPassword());
		ed.setPhone(d.getPhone());
		ed.setEmail(d.getEmail());
		ed.setConsultationFee(d.getConsultationFee());
		ed.setExperience(d.getExperience());
		ed.setStatus(d.getStatus());
		ed.setRegistrationNo(d.getRegistrationNo());
		return ds.createDoctor(ed);
	}
	
}
