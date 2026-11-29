package com.abs.www.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abs.www.Entity.DoctorAvailability;
import com.abs.www.Service.DoctorAvailabilityService;
import com.abs.www.dto.DoctorAvailability.AvailabilityCreateRequest;
import com.abs.www.dto.DoctorAvailability.AvailabilityUpdateRequest;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/v1/doctoravailability")
public class DoctorAvailabilityController {
	private final DoctorAvailabilityService das;
	public DoctorAvailabilityController(DoctorAvailabilityService das) {
		this.das=das;
	}
	@PostMapping()
	public ResponseEntity<DoctorAvailability> createSlot(@Valid @RequestBody AvailabilityCreateRequest d) {
		DoctorAvailability s=das.createDoctorAvailability(d);
		return new ResponseEntity<>(s,HttpStatus.CREATED);
	}
	@GetMapping()
	public ResponseEntity <List<DoctorAvailability>> viewSlots() {
		List<DoctorAvailability> da=das.getAllDoctorAvailability();
		return ResponseEntity.ok(da);
	}
	@PutMapping("/{id}")
	public DoctorAvailability updateSlots(@PathVariable Long id,@Valid @RequestBody AvailabilityUpdateRequest d) {
		DoctorAvailability es=das.updateDoctorAvailability(id, d);
		return es;
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteSlot(@PathVariable Long id) {
		das.deleteDoctorAvailability(id);
		return ResponseEntity.noContent().build();
	}
	
}
