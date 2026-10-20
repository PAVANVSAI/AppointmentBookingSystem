package com.abs.www.Controller;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abs.www.Service.AdminService;
import com.abs.www.entity.Admin;
@RestController
@RequestMapping("/api/v1/admin/hospitals")
public class AdminController {
	private final AdminService as;
	public AdminController(AdminService as) {
		this.as=as;
	}
	@GetMapping("/{id}")
	public ResponseEntity <Admin>getProfile(@PathVariable Long id) {
		Admin a=as.getAdminById(id);
		return ResponseEntity.ok(a);
	}
	@GetMapping("/count")
	public ResponseEntity <Map<String,Integer>>getCount() {
		Map<String,Integer> a=as.getCounts();
		return ResponseEntity.ok(a);
	}
	
}
