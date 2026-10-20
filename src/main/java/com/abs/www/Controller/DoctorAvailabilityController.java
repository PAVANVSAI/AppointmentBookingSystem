package com.abs.www.Controller;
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

import com.abs.www.Service.DoctorAvailabilityService;
import com.abs.www.entity.DoctorAvailability;
@RestController
@RequestMapping("/api/v1/doctoravailability")
public class DoctorAvailabilityController {
	private final DoctorAvailabilityService das;
	public DoctorAvailabilityController(DoctorAvailabilityService das) {
		this.das=das;
	}
	@PostMapping() 
	public ResponseEntity<DoctorAvailability> createSlot(@RequestBody DoctorAvailability d) {
		DoctorAvailability s=das.createDoctorAvailability(d);
		return new ResponseEntity<>(s,HttpStatus.CREATED);
	}
	@GetMapping()
	public ResponseEntity <List<DoctorAvailability>> viewSlots() {
		List<DoctorAvailability> da=das.getAllDoctorAvailability();
		return ResponseEntity.ok(da);
	}
	@PutMapping("/{id}")
	public DoctorAvailability updateSlots(@PathVariable Long id,@RequestBody DoctorAvailability d) {
		DoctorAvailability es=das.getDoctorAvailability(id);
		es.setDoctorId(d.getDoctorId());
		es.setDate(d.getDate());
		es.setStartTime(d.getStartTime());
		es.setEndTime(d.getEndTime());
		es.setStatus(d.getStatus());
		return das.createDoctorAvailability(es);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteSlot(@PathVariable Long id) {
		das.deleteDoctorAvailability(id);
		return ResponseEntity.noContent().build();
	}
	
}
