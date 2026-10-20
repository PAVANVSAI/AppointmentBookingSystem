package com.abs.www.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abs.www.Service.HospitalClinicService;
import com.abs.www.entity.HospitalClinic;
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
	
}
