package com.abs.www.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.MailException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abs.www.Entity.Appointment;
import com.abs.www.Entity.AppointmentStatus;
import com.abs.www.Entity.Doctor;
import com.abs.www.Entity.DoctorAvailability;
import com.abs.www.Entity.Patient;
import com.abs.www.Entity.Role;
import com.abs.www.Entity.User;
import com.abs.www.Exception.ResourceNotFoundException;
import com.abs.www.Repository.AppointmentRepository;
import com.abs.www.Repository.DoctorAvailabilityRepository;
import com.abs.www.Repository.DoctorRepository;
import com.abs.www.Repository.PatientRepository;
import com.abs.www.Repository.UserRepository;
import com.abs.www.dto.Appointment.AppointmentBookingRequest;
import com.abs.www.dto.Appointment.AppointmentCancelRequest;
@Service
public class AppointmentService {
	private static final Logger log = LoggerFactory.getLogger(AppointmentService.class);
	private final  AppointmentRepository apr;
	private final DoctorAvailabilityRepository dar;
	private final PatientRepository pr;
	private final UserRepository ur;
	private final DoctorRepository dr;
	private final EmailService es;
	public AppointmentService(PatientRepository pr, DoctorAvailabilityRepository dar, AppointmentRepository apr, UserRepository ur, DoctorRepository dr, EmailService es) {
		this.pr = pr;
		this.dar = dar;
		this.apr = apr;
		this.ur = ur;
		this.dr = dr;
		this.es = es;
	}
	@Transactional
	public Appointment createAppointment(AppointmentBookingRequest a) {
		Authentication auth=SecurityContextHolder.getContext().getAuthentication();
		String email=auth.getName();
		Patient p=pr.findByUser_Email(email).orElseThrow(()-> new ResourceNotFoundException("Patient not found with Email: " + email));
		DoctorAvailability slot=dar.findById(a.availabilityId()).orElseThrow(()-> new ResourceNotFoundException("Availability not found with ID: " + a.availabilityId()));
		Doctor d=dr.findById(slot.getDoctorId()).orElseThrow(()-> new ResourceNotFoundException("Doctor not found with ID: " + slot.getDoctorId()));
		if(!"AVAILABLE".equals(slot.getStatus())) {
			throw new IllegalStateException("This availability slot is no longer available for booking.");
		}
		if (apr.existsByAvailabilityIdAndStatusIn(a.availabilityId(),List.of(AppointmentStatus.BOOKED,AppointmentStatus.COMPLETED))) {
			throw new IllegalStateException("An appointment has already been booked for this availability slot.");
	    }
		Appointment appointment = new Appointment();
		appointment.setPatientId(p.getPatientId());
		appointment.setAvailabilityId(a.availabilityId());
		appointment.setStatus(AppointmentStatus.BOOKED);
		appointment.setBookingDateTime(LocalDateTime.now());
		appointment.setCancellationReason(null);
		slot.setStatus("BOOKED");
		dar.save(slot);
		Appointment sa=apr.save(appointment);
		String patientEmail=p.getUser().getEmail();
		String subject="Appointment Booking Confirmation";
		String body="Hello,\n\nYour Appointment (ID: "+sa.getAppointmentId()+") with Dr. "+d.getName()+" has been BOOKED.\n\nThank you!";
		try {
			es.sendEmail(patientEmail, subject, body);
		} catch(MailException ex) {
			log.error("Failed to send booking confirmation email to {} for appointment ID {}: {}",
                    patientEmail, sa.getAppointmentId(), ex.getMessage());
		}
		
		return sa;
	}
	public List<Appointment> viewAppointments() {
		Authentication auth=SecurityContextHolder.getContext().getAuthentication();
		String email=auth.getName();
		User cu=ur.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("User not found with email: " + email));
		Role role=cu.getRole();
		if(role==Role.PATIENT) {
			Patient p=pr.findByUser_Email(email).orElseThrow(() -> new ResourceNotFoundException("Patient not found with email: " + email));
			return apr.findByPatientId(p.getPatientId());
		} else if(role==Role.DOCTOR) {
			Doctor d=dr.findByUser_Email(email).orElseThrow(() -> new ResourceNotFoundException("Doctor not found with email: " + email));
			Long doctorId = d.getDoctorId();
			List<DoctorAvailability> slots = dar.findByDoctorId(doctorId);
			List<Appointment> dap=new ArrayList<>();
			for(DoctorAvailability slot: slots) {
				List<Appointment> ap=apr.findByAvailabilityId(slot.getAvailabilityId());
				dap.addAll(ap);
			}
			return dap;
		} else if(role==Role.ADMIN) {
			return apr.findAll();
		} else {
			throw new AccessDeniedException("Unauthorized role: " + role);
		}
	}
	@Transactional(readOnly = true)
	public Appointment viewAppointmentById(Long id) {
		Appointment appointment =apr.findById(id).orElseThrow(() -> new ResourceNotFoundException("Appointment not found with ID: " + id));
		Authentication auth=SecurityContextHolder.getContext().getAuthentication();
		String email=auth.getName();
		User cu=ur.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("User not found with email: " + email));
		Role role=cu.getRole();
		if(role==Role.PATIENT) {
			Patient p=pr.findByUser_Email(email).orElseThrow(() -> new ResourceNotFoundException("Patient not found with email: " + email));
			if (!appointment.getPatientId().equals(p.getPatientId())) {
                throw new AccessDeniedException("Access Denied: You can only view your own appointments.");
            }
			return appointment;
		} else if(role==Role.DOCTOR) {
			Doctor d=dr.findByUser_Email(email).orElseThrow(() -> new ResourceNotFoundException("Doctor not found with email: " + email));
			DoctorAvailability slot = dar.findById(appointment.getAvailabilityId()).orElseThrow(() -> new ResourceNotFoundException("Linked availability slot not found."));
			if (!slot.getDoctorId().equals(d.getDoctorId())) {
                throw new AccessDeniedException("Access Denied: This appointment does not belong to your schedule.");
            }
			return appointment;
		} else if(role==Role.ADMIN) {
			return appointment;
		} else {
			throw new AccessDeniedException("Unauthorized role: " + role);
		}
	}
	@Transactional
	public Appointment cancelAppointment(Long id,AppointmentCancelRequest acr) {
		Appointment appointment = apr.findById(id).orElseThrow(() -> new ResourceNotFoundException("Appointment not found with ID: " + id));
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String email = auth.getName();
		Patient patient = pr.findByUser_Email(email).orElseThrow(() -> new ResourceNotFoundException("Patient not found with email: " + email));
	    if (!appointment.getPatientId().equals(patient.getPatientId())) {
	            throw new AccessDeniedException("Access Denied: You can only cancel your own appointments.");
	    }
	    if (appointment.getStatus() != AppointmentStatus.BOOKED) {
            throw new IllegalStateException("Only BOOKED appointments can be cancelled. Current status: " + appointment.getStatus());
        }
	    appointment.setStatus(AppointmentStatus.CANCELLED);
	    appointment.setCancellationReason(acr.cancellationReason());
	    DoctorAvailability slot=dar.findById(appointment.getAvailabilityId()).orElseThrow(() -> new ResourceNotFoundException("Linked availability slot not found with ID: " + appointment.getAvailabilityId()));
	    Doctor doctor = dr.findById(slot.getDoctorId())
	            .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with ID: " + slot.getDoctorId()));
	    slot.setStatus("AVAILABLE");
	    dar.save(slot);
	    Appointment apt=apr.save(appointment);
	    String patientEmail=patient.getUser().getEmail();
	    String subject = "Appointment Cancellation Confirmation";

	    String body = "Hello,\n\n"
	            + "Your Appointment (ID: " + apt.getAppointmentId()
	            + ") with Dr. " + doctor.getName()
	            + " has been CANCELLED.\n\n"
	            + "Cancellation Reason: " + acr.cancellationReason()
	            + "\n\nThank you!";
	    try {
	    	es.sendEmail(patientEmail, subject, body);
	    } catch(MailException ex) {
	    	log.error("Failed to send cancelling confirmation email to {} for appointment ID {}: {}",
                    patientEmail, appointment.getAppointmentId(), ex.getMessage());
	    }
	    return apt;
	}
	@Transactional
	public Appointment completeAppointment(Long id) {
		Appointment at=apr.findById(id).orElseThrow(() -> new ResourceNotFoundException("Appointment not found with ID: " + id));
		Authentication auth=SecurityContextHolder.getContext().getAuthentication();
		String email=auth.getName();
		Patient patient = pr.findById(at.getPatientId()).orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + at.getPatientId()));
		Doctor d=dr.findByUser_Email(email).orElseThrow(()-> new ResourceNotFoundException("Doctor not found with Email: " + email));
		DoctorAvailability slot=dar.findById(at.getAvailabilityId()).orElseThrow(()-> new ResourceNotFoundException("Availability not found with ID: " + at.getAvailabilityId()));
		if (!slot.getDoctorId().equals(d.getDoctorId())) {
			throw new AccessDeniedException("You are not authorized to complete this appointment.");
	    }
		if (at.getStatus() != AppointmentStatus.BOOKED) {
			throw new IllegalStateException("Only BOOKED appointments can be marked as COMPLETED.");
		}
		at.setStatus(AppointmentStatus.COMPLETED);
		Appointment apt=apr.save(at);
		String patientEmail=patient.getUser().getEmail();
		String subject = "Appointment Completion Confirmation";

		String body = "Hello,\n\n"
		        + "Your Appointment (ID: " + apt.getAppointmentId()
		        + ") with Dr. " + d.getName()
		        + " has been marked as COMPLETED.\n\n"
		        + "Thank you for choosing our service!";
		try {
			es.sendEmail(patientEmail, subject, body);
		} catch (MailException ex) {
			log.error("Failed to send completion confirmation email to {} for appointment ID {}: {}",
                    patientEmail, apt.getAppointmentId(), ex.getMessage());
		}
		return apt;
	}
	public void deleteAppointment(Long id) {
		apr.deleteById(id);
	}
	
}
