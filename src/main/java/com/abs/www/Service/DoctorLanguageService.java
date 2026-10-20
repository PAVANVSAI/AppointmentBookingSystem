package com.abs.www.Service;

import java.util.List;

import com.abs.www.Repository.DoctorLanguageRepository;
import com.abs.www.entity.DoctorLanguage;

public class DoctorLanguageService {
	private final DoctorLanguageRepository dlr;
	public DoctorLanguageService(DoctorLanguageRepository dlr) {
		this.dlr=dlr;
	}
	public List<DoctorLanguage> getAllDoctorLanguage() {
		return dlr.findAll();
	}
	public DoctorLanguage getDoctorLanguage(Long id) {
		return dlr.findById(id).orElse(null);
	}
	public DoctorLanguage createDoctorLanguage(DoctorLanguage a) {
		return dlr.save(a);
	}
	public void deleteDoctorLanguage(Long id) {
		dlr.deleteById(id);
	}
}
