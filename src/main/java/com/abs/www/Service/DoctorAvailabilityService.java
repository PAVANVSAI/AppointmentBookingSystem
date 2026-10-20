package com.abs.www.Service;
import java.util.List;

import com.abs.www.Repository.DoctorAvailabilityRepository;
import com.abs.www.entity.DoctorAvailability;
public class DoctorAvailabilityService {
	private DoctorAvailabilityRepository dar;
	public DoctorAvailabilityService(DoctorAvailabilityRepository dar) {
		this.dar=dar;
	}
	public List<DoctorAvailability> getAllDoctorAvailability() {
		return dar.findAll();
	}
	public DoctorAvailability getDoctorAvailability(Long id) {
		return dar.findById(id).orElse(null);
	}
	public DoctorAvailability createDoctorAvailability(DoctorAvailability a) {
		return dar.save(a);
	}
	public void deleteDoctorAvailability(Long id) {
		dar.deleteById(id);
	}
}
