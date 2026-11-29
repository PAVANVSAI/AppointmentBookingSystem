package com.abs.www.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.abs.www.Entity.Specialization;
import com.abs.www.Repository.SpecializationRepository;

@Service
public class SpecializationService {
	private final SpecializationRepository sr;
	public SpecializationService(SpecializationRepository sr) {
		this.sr=sr;
	}
	public List<Specialization> getAllSpecialization() {
		return sr.findAll();
	}
	public Specialization getSpecializationById(Long id) {
		return sr.findById(id).orElse(null);
	}
	public Specialization createSpecialization(Specialization a) {
		return sr.save(a);
	}
	public void deleteSpecialization(Long id) {
		sr.deleteById(id);
	}
}
