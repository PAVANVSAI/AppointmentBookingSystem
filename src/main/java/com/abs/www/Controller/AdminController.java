package com.abs.www.controller;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abs.www.Entity.Admin;
import com.abs.www.Service.AdminService;
@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {
	private final AdminService as;
	public AdminController(AdminService as) {
		this.as=as;
	}
	@GetMapping("/hospitals/{id}")
	public ResponseEntity <Admin>getProfile(@PathVariable Long id) {
		Admin a=as.getAdminById(id);
		return ResponseEntity.ok(a);
	}
	@GetMapping("/hospitals/count")
	public ResponseEntity <Map<String,Integer>>getCount() {
		Map<String,Integer> a=as.getCounts();
		return ResponseEntity.ok(a);
	}
	@PutMapping("/doctors/{id}/approve")
	public ResponseEntity<String> giveApproval(@PathVariable Long id) {
		as.getApproval(id);
		String s="Success";
		return ResponseEntity.ok(s);
	}
	
}
