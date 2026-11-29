package com.abs.www.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.abs.www.Entity.HospitalClinic;
import com.abs.www.Exception.PhoneAlreadyExistsException;
import com.abs.www.Exception.ResourceNotFoundException;
import com.abs.www.Repository.HospitalClinicRepository;
import com.abs.www.dto.HospitalClinic.HospitalClinicCreateRequest;
import com.abs.www.dto.HospitalClinic.HospitalClinicUpdateRequest;
@Service
public class HospitalClinicService {
	private final HospitalClinicRepository hcr;
	public HospitalClinicService(HospitalClinicRepository hcr) {
		this.hcr=hcr;
	}
	public List<HospitalClinic> getAllHospitalClinic() {
		return hcr.findAll();
	}
	public HospitalClinic getHospitalClinicById(Long id) {
		return hcr.findById(id).orElseThrow(()-> new ResourceNotFoundException("Not Found With ID: "+id));
	}
	public HospitalClinic createHospitalClinic(HospitalClinicCreateRequest a) {
		HospitalClinic hc=new HospitalClinic();
		hc.setName(a.name());
		hc.setAddress(a.address());
		hc.setPhone(a.phone());
		hc.setLocation(a.location());
		hc.setType(a.type());
		hc.setStatus("ACTIVE");
		return hcr.save(hc);
	}
	public void deleteHospitalClinic(Long id) {
		hcr.deleteById(id);
	}
	public HospitalClinic updateHospitalClinic(Long id,HospitalClinicUpdateRequest hur) {
		HospitalClinic hc=hcr.findById(id).orElseThrow(()-> new ResourceNotFoundException("Not Found With ID: "+id));
		if(hcr.existsByPhoneAndHospitalIdNot(hur.phone(), id)) {
			throw new PhoneAlreadyExistsException("Phone Number Already Exist!");
		}
		hc.setName(hur.name());
		hc.setPhone(hur.phone());
		hc.setAddress(hur.address());
		hc.setLocation(hur.location());
		hc.setType(hur.type());
		HospitalClinic hs=hcr.save(hc);
		return hs;
	}
	public HospitalClinic changeState(Long id) {
		HospitalClinic hc=hcr.findById(id).orElseThrow(()-> new ResourceNotFoundException("Not Found With ID: "+id));
		hc.setStatus("INACTIVE");
		HospitalClinic hC=hcr.save(hc);
		return hC;
	}
}
