package com.abs.www.Service;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abs.www.Entity.Doctor;
import com.abs.www.Entity.DoctorLanguage;
import com.abs.www.Exception.DuplicateAssignmentException;
import com.abs.www.Exception.ResourceNotFoundException;
import com.abs.www.Repository.DoctorLanguageRepository;
import com.abs.www.Repository.DoctorRepository;
import com.abs.www.Repository.LanguageRepository;
import com.abs.www.dto.DoctorLanguage.DoctorLanguageRequest;
@Service
public class DoctorLanguageService {
	private final DoctorLanguageRepository dlr;
	private final DoctorRepository dr;
	private final LanguageRepository lr;
	public DoctorLanguageService(DoctorLanguageRepository dlr,DoctorRepository dr,LanguageRepository lr) {
		this.dlr=dlr;
		this.dr=dr;
		this.lr=lr;
	}
	public List<DoctorLanguage> getAllDoctorLanguage() {
		return dlr.findAll();
	}
	public DoctorLanguage getDoctorLanguage(Long id) {
		return dlr.findById(id).orElse(null);
	}
	@Transactional
	public DoctorLanguage addLanguage(DoctorLanguageRequest a) {
		Authentication auth=SecurityContextHolder.getContext().getAuthentication();
		String email=auth.getName();
		Doctor d=dr.findByUser_Email(email).orElseThrow(()-> new ResourceNotFoundException("Doctor Not Found With Email: "+email));
		if(!lr.existsById(a.languageId())) {
			throw new ResourceNotFoundException("Language Doesn't Exist!");
		}
		if(dlr.existsByDoctorIdAndLanguageId(d.getDoctorId(), a.languageId())) {
			throw new DuplicateAssignmentException("Duplicate! Language Found");
		}
		DoctorLanguage dl=new DoctorLanguage();
		dl.setDoctorId(d.getDoctorId());
		dl.setLanguageId(a.languageId());
		DoctorLanguage e=dlr.save(dl);
		return  e;
	}
	public List<DoctorLanguage> getLanguage() {
		Authentication auth=SecurityContextHolder.getContext().getAuthentication();
		String email=auth.getName();
		Doctor d=dr.findByUser_Email(email).orElseThrow(()-> new ResourceNotFoundException("Doctor Not Found With Email: "+email));
		List<DoctorLanguage> dl=dlr.findAllByDoctorId(d.getDoctorId());
		return  dl;
	}
	public void deleteDoctorLanguage(Long id) {
		Authentication auth=SecurityContextHolder.getContext().getAuthentication();
		String email=auth.getName();
		Doctor d=dr.findByUser_Email(email).orElseThrow(()-> new ResourceNotFoundException("Doctor Not Found With Email: "+email));
		DoctorLanguage dl=dlr.findByDoctorLanguageIdAndDoctorId(id, d.getDoctorId()).orElseThrow(()-> new ResourceNotFoundException("Not Found!"));
		dlr.delete(dl);
	}
}
