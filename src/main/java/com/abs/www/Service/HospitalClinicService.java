package com.abs.www.Service;

import java.util.List;

import com.abs.www.Repository.HospitalClinicRepository;
import com.abs.www.entity.HospitalClinic;

public class HospitalClinicService {
	private final HospitalClinicRepository hcr;
	public HospitalClinicService(HospitalClinicRepository hcr) {
		this.hcr=hcr;
	}
	public List<HospitalClinic> getAllHospitalClinic() {
		return hcr.findAll();
	}
	public HospitalClinic getHospitalClinicById(Long id) {
		return hcr.findById(id).orElse(null);
	}
	public HospitalClinic createHospitalClinic(HospitalClinic a) {
		return hcr.save(a);
	}
	public void deleteHospitalClinic(Long id) {
		hcr.deleteById(id);
	}
}
