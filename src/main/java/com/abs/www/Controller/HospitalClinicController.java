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

import com.abs.www.Entity.HospitalClinic;
import com.abs.www.Service.HospitalClinicService;
import com.abs.www.dto.HospitalClinic.HospitalClinicCreateRequest;
import com.abs.www.dto.HospitalClinic.HospitalClinicUpdateRequest;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/v1")
public class HospitalClinicController {
	private HospitalClinicService hcs;
	public HospitalClinicController(HospitalClinicService hcs) {
		this.hcs=hcs;
	}
	@GetMapping()
	public ResponseEntity<List<HospitalClinic>> listAll() {
		List<HospitalClinic> hc=hcs.getAllHospitalClinic();
		return ResponseEntity.ok(hc);
	}
	@PostMapping("/hospitals")
	public ResponseEntity<HospitalClinic> createnewHospitalClinic(@Valid @RequestBody HospitalClinicCreateRequest hcr) {
		HospitalClinic hc=hcs.createHospitalClinic(hcr);
		return ResponseEntity.status(HttpStatus.CREATED).body(hc);
	}
	@PutMapping("/hospitals/{id}")
	public ResponseEntity<HospitalClinic> updateAlreadyHospitalClinic(@PathVariable Long id,@Valid @RequestBody HospitalClinicUpdateRequest hur) {
		HospitalClinic hc=hcs.updateHospitalClinic(id, hur);
		return ResponseEntity.ok(hc);
	}
	@DeleteMapping("/hospitals/{id}")
	public ResponseEntity<HospitalClinic> deleteHospital(@PathVariable Long id) {
		HospitalClinic hc =hcs.changeState(id);
		return ResponseEntity.ok(hc);
	}
}
