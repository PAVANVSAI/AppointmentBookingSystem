package com.abs.www.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abs.www.Entity.Appointment;
import com.abs.www.Service.AppointmentService;
import com.abs.www.dto.Appointment.AppointmentBookingRequest;
import com.abs.www.dto.Appointment.AppointmentCancelRequest;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {
	private final AppointmentService as;
	
	public AppointmentController(AppointmentService as) {
		this.as = as;
	}
	@PostMapping()
	public ResponseEntity<Appointment> bookAppointment(@Valid @RequestBody AppointmentBookingRequest abr) {
		Appointment a=as.createAppointment(abr);
		return  ResponseEntity.status(HttpStatus.CREATED).body(a);
	}
	@PatchMapping("/{id}/cancel")
	public ResponseEntity<Appointment> cancelAppointment(@PathVariable Long id,@Valid @RequestBody AppointmentCancelRequest acr) {
		Appointment am=as.cancelAppointment(id, acr);
		return ResponseEntity.ok(am);
	}
	@PatchMapping("/{id}/complete")
	public ResponseEntity<Appointment> completeAppointment(@PathVariable Long id) {
		Appointment am=as.completeAppointment(id);
		return ResponseEntity.ok(am);
	}
	@GetMapping()
	public ResponseEntity<List<Appointment>> geAlltAppointments() {
		List<Appointment> apt=as.viewAppointments();
		return ResponseEntity.ok(apt);
	}
	@GetMapping("/{id}")
	public ResponseEntity<Appointment> getAppointment(@PathVariable Long id) {
		Appointment apt=as.viewAppointmentById(id);
		return ResponseEntity.ok(apt);
	}
}
