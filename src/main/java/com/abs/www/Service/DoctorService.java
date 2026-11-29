package com.abs.www.Service;

import java.time.OffsetDateTime;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abs.www.Entity.Doctor;
import com.abs.www.Entity.Role;
import com.abs.www.Entity.User;
import com.abs.www.Exception.DoctorRegistrationAlreadyExistsException;
import com.abs.www.Exception.EmailAlreadyExistsException;
import com.abs.www.Exception.PhoneAlreadyExistsException;
import com.abs.www.Exception.ResourceNotFoundException;
import com.abs.www.Repository.DoctorRepository;
import com.abs.www.Repository.UserRepository;
import com.abs.www.dto.doctor.DoctorCreateRequest;
import com.abs.www.dto.doctor.DoctorResponse;
import com.abs.www.dto.doctor.DoctorUpdateRequest;
@Service
public class DoctorService {
	private final DoctorRepository dr;
	private final UserRepository ur;
	private final PasswordEncoder pe;
	public DoctorService(DoctorRepository dr,UserRepository ur,PasswordEncoder pe) {
		this.dr=dr;
		this.ur=ur;
		this.pe=pe;
	}
	public List<DoctorResponse> getAllDoctor() {
	    return dr.findByStatus("ACTIVE")
	            .stream()
	            .map(DoctorResponse::new)
	            .toList();
	}
	public DoctorResponse getByDoctorId(Long id) {
		return dr.findById(id)
				.map(DoctorResponse::new)
				.orElse(null);
	}
	@Transactional
	public DoctorResponse createDoctor(DoctorCreateRequest dcr) {
		String em=dcr.email();
		User user=new User();
		if(ur.existsByEmail(em)) {
			throw new EmailAlreadyExistsException("A user account with the email '" + em + "' already exists.");
		}
		if(dr.existsByRegistrationNo(dcr.registrationNo())) {
			throw new DoctorRegistrationAlreadyExistsException("A doctor is already registered with registration number: " + dcr.registrationNo());
		}
		user.setEmail(em);
		user.setPassword(pe.encode(dcr.initialPassword()));
		user.setRole(Role.DOCTOR);
		user.setEnabled(false);
		user=ur.save(user);
		Doctor doctor=new Doctor();
		doctor.setName(dcr.name());
		if(dr.existsByPhone(dcr.phone())) {
			throw new PhoneAlreadyExistsException("The phone number '\" + dcr.phone() + \"' is already registered to another doctor.");
		}
		doctor.setPhone(dcr.phone());
		doctor.setQualification(dcr.qualification());
		doctor.setSpecializationId(dcr.specializationId());
		doctor.setConsultationFee(dcr.consultationFee());
		doctor.setExperience(dcr.experience());
		doctor.setHospitalId(dcr.hospitalId());
		doctor.setUser(user);
		doctor.setRegistrationNo(dcr.registrationNo());
		doctor.setStatus("PENDING");
		doctor.setCreatedAt(OffsetDateTime.now());
		Doctor d=dr.save(doctor);
		return new DoctorResponse(d);
	}
	public void deleteDoctor(Long id) {
		dr.deleteById(id);
	}
	private Doctor ownershipVerification() {
		Authentication auth=SecurityContextHolder.getContext().getAuthentication();
		String email=auth.getName();
		Doctor r=dr.findByUser_Email(email).orElseThrow(()->new ResourceNotFoundException("Doctor profile not found with Email: " + email));
		return r;
	}
	@Transactional
	public DoctorResponse updateDoctor(Long id,DoctorUpdateRequest dR) {
		Doctor oV=ownershipVerification();
		Doctor e=dr.findById(id).orElseThrow(()-> new ResourceNotFoundException("Doctor profile not found with ID: " + id));
		if(!e.getDoctorId().equals(oV.getDoctorId())) {
			throw new AccessDeniedException("Access Denied!");
		}
		if(dr.existsByPhoneAndDoctorIdNot(dR.phone(),id)) {
			throw new PhoneAlreadyExistsException("Phone Number Already Exist!");
		}
		e.setName(dR.name());
		e.setPhone(dR.phone());
		e.setQualification(dR.qualification());
		e.setExperience(dR.experience());
		e.setConsultationFee(dR.consultationFee());
		Doctor t=dr.save(e);
		return new DoctorResponse(t);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
