package com.abs.www.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abs.www.Entity.DoctorLanguage;
import com.abs.www.Service.DoctorLanguageService;
import com.abs.www.dto.DoctorLanguage.DoctorLanguageRequest;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/v1/doctorlanguage")
public class DoctorLanguageController {
	private final DoctorLanguageService dls;
	public DoctorLanguageController(DoctorLanguageService dls) {
		this.dls=dls;
	}
	@GetMapping("/{id}")
	public ResponseEntity <DoctorLanguage> viewDoctorLanguage(@PathVariable Long id) {
		DoctorLanguage dl=dls.getDoctorLanguage(id);
		return ResponseEntity.ok(dl);
	}
	@GetMapping()
	public ResponseEntity<List<DoctorLanguage>> viewAllDoctorsLanguage() {
		List<DoctorLanguage> dl=dls.getLanguage();
		return ResponseEntity.ok(dl);
	}
	@PostMapping()
	public ResponseEntity<DoctorLanguage> addLanguage(@Valid @RequestBody DoctorLanguageRequest d) {
		DoctorLanguage dd=dls.addLanguage(d);
		return new ResponseEntity<>(dd,HttpStatus.CREATED);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteLanguage(@PathVariable Long id) {
		dls.deleteDoctorLanguage(id);
		return ResponseEntity.noContent().build();
	}
}
