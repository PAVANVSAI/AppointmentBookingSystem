package com.abs.www.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.abs.www.Service.DoctorService;
import com.abs.www.dto.doctor.DoctorCreateRequest;
import com.abs.www.dto.doctor.DoctorResponse;
import com.abs.www.dto.doctor.DoctorUpdateRequest;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {
	private final DoctorService ds;
	public DoctorController(DoctorService ds) {
		this.ds=ds;
	}
	@GetMapping()
	public ResponseEntity <List<DoctorResponse>> viewAll() {
		List<DoctorResponse> d=ds.getAllDoctor();
		return ResponseEntity.ok(d);
	}
	@GetMapping("/{id}")
	public ResponseEntity <DoctorResponse> viewDoctorProfile(@PathVariable Long id) {
		DoctorResponse d=ds.getByDoctorId(id);
		return ResponseEntity.ok(d);
	}
	@PostMapping()
	public ResponseEntity<DoctorResponse> createDoctor(@Valid @RequestBody DoctorCreateRequest dR) {
		DoctorResponse dd=ds.createDoctor(dR);
		return ResponseEntity.status(HttpStatus.CREATED).body(dd);
	}
	@PutMapping("/{id}")
	public ResponseEntity<DoctorResponse> updateDoctorDetails(@PathVariable Long id,@Valid @RequestBody DoctorUpdateRequest dur) {
		DoctorResponse dt=ds.updateDoctor(id, dur);
		return ResponseEntity.ok(dt);
	}
	
	
}
