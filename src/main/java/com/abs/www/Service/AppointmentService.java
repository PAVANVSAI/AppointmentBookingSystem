package com.abs.www.Service;
import java.util.List;

import com.abs.www.Repository.AppointmentRepository;
import com.abs.www.entity.Appointment;
public class AppointmentService {
	private final AppointmentRepository apr;
	public AppointmentService(AppointmentRepository apr) {
		this.apr=apr;
	}
	public List<Appointment> getAllAppointment() {
		return apr.findAll();
	}
	public Appointment getAppointmentById(Long id) {
		return apr.findById(id).orElse(null);
	}
	public Appointment createAppointment(Appointment a) {
		return apr.save(a);
	}
	public void deleteAppointment(Long id) {
		apr.deleteById(id);
	}
}
