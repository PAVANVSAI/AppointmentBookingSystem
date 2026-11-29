package com.abs.www.Service;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abs.www.Entity.Doctor;
import com.abs.www.Entity.DoctorAvailability;
import com.abs.www.Entity.Role;
import com.abs.www.Entity.User;
import com.abs.www.Exception.ResourceNotFoundException;
import com.abs.www.Repository.DoctorAvailabilityRepository;
import com.abs.www.Repository.DoctorRepository;
import com.abs.www.Repository.UserRepository;
import com.abs.www.dto.DoctorAvailability.AvailabilityCreateRequest;
import com.abs.www.dto.DoctorAvailability.AvailabilityUpdateRequest;

@Service
public class DoctorAvailabilityService {
	private final  DoctorRepository dr;
	private final DoctorAvailabilityRepository dar;
	private final UserRepository ur;
	private static final Logger log = LoggerFactory.getLogger(DoctorAvailabilityService.class);

	public DoctorAvailabilityService(DoctorRepository dr, UserRepository ur, DoctorAvailabilityRepository dar) {
		this.dr = dr;
		this.ur = ur;
		this.dar = dar;
	}
	private Doctor ownershipVerification() {
		Authentication auth=SecurityContextHolder.getContext().getAuthentication();
		String email=auth.getName();
		Doctor r=dr.findByUser_Email(email).orElseThrow(()->new ResourceNotFoundException("Doctor not found with Email: " + email));
		return r;
	}
	public List<DoctorAvailability> getAllDoctorAvailability() {
		Authentication auth=SecurityContextHolder.getContext().getAuthentication();
		String email=auth.getName();
		User cu=ur.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("User not found with email: " + email));
		Role role=cu.getRole();
		if(role==Role.DOCTOR) {
			Doctor doctor=dr.findByUser_Email(cu.getEmail()).orElseThrow(()-> new ResourceNotFoundException("Doctor profile not found for user: " + cu.getEmail()));
			return dar.findByDoctorId(doctor.getDoctorId());
		} else if(role==Role.PATIENT) {
			return dar.findByStatus("AVAILABLE");
		} else if(role==Role.ADMIN) {
			return dar.findAll();
		} else {
			throw new AccessDeniedException("Unauthorized role: " + role);
		}
	}
	public DoctorAvailability getDoctorAvailability(Long id) {
		DoctorAvailability slot = dar.findById(id).orElseThrow(() -> new ResourceNotFoundException("Availability slot not found with ID: " + id));
		Authentication auth=SecurityContextHolder.getContext().getAuthentication();
		String email=auth.getName();
		User cu=ur.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("User not found with email: " + email));
		Role role=cu.getRole();
		if(role==Role.DOCTOR) {
			Doctor doctor=dr.findByUser(cu).orElseThrow(()-> new ResourceNotFoundException("Doctor profile not found for user: " + cu.getEmail()));
			if(!slot.getDoctorId().equals(doctor.getDoctorId())) {
				throw new AccessDeniedException("Access Denied: You can only view your own availability slots.");
			}
			return slot;
		} else if(role==Role.PATIENT) {
			 if (!"AVAILABLE".equals(slot.getStatus())) {
	                throw new AccessDeniedException("Access Denied: This availability slot is not available.");
	            }
			 return slot;
		} else if(role==Role.ADMIN) {
			return slot;
		} else {
			throw new AccessDeniedException("Unauthorized role: " + role);
		}
	}
	public DoctorAvailability createDoctorAvailability(AvailabilityCreateRequest a) {
		Doctor oV=ownershipVerification();
		DoctorAvailability e=new DoctorAvailability();
		if(!a.startTime().isBefore(a.endTime())) {
			throw new IllegalArgumentException("Start time must be strictly before end time");
		}
		e.setDoctorId(oV.getDoctorId());
		e.setDate(a.date());
		e.setStartTime(a.startTime());
		e.setEndTime(a.endTime());
		e.setStatus("AVAILABLE");
		if(dar.existsOverLappingSlot(oV.getDoctorId(), a.date(), a.startTime(), a.endTime())) {
			throw new IllegalArgumentException("Availability slot overlaps with an existing slot");
		}
		return dar.save(e);
	}
	@Transactional
	public DoctorAvailability updateDoctorAvailability(Long id,AvailabilityUpdateRequest dR) {
		log.info("UPDATE METHOD STARTED");
		Doctor oV=ownershipVerification();
		DoctorAvailability e=dar.findById(id).orElseThrow(()-> new ResourceNotFoundException("Availability not found with ID: " + id));
		if(!e.getDoctorId().equals(oV.getDoctorId())) {
			throw new AccessDeniedException("Access Denied!");
		}
		if(!dR.startTime().isBefore(dR.endTime())) {
			throw new IllegalArgumentException("Start time must be strictly before end time");
		}
		e.setStartTime(dR.startTime());
		e.setEndTime(dR.endTime());
		e.setDate(dR.date());
		if(dar.existsOverlappingSlot(id,oV.getDoctorId(), dR.date(), dR.startTime(), dR.endTime())) {
			throw new IllegalArgumentException("Availability slot overlaps with an existing slot");
		}
		log.info("REACHED SAVE");
		DoctorAvailability t=dar.save(e);
		return t;
	}
	public void deleteDoctorAvailability(Long id) {
		Doctor oV=ownershipVerification();
		DoctorAvailability e=dar.findById(id).orElseThrow(()-> new ResourceNotFoundException("Availability not found with ID: " + id));
		if(!oV.getDoctorId().equals(e.getDoctorId())) {
			throw new AccessDeniedException("Access Denied!");
		}
		dar.deleteById(id);
	}
}
