package com.abs.www.Service;

import java.time.OffsetDateTime;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.abs.www.Entity.Patient;
import com.abs.www.Entity.Role;
import com.abs.www.Entity.User;
import com.abs.www.Exception.EmailAlreadyExistsException;
import com.abs.www.Repository.PatientRepository;
import com.abs.www.Repository.UserRepository;
import com.abs.www.dto.RegistrationRequest;
import com.abs.www.dto.auth.AuthResponse;
import com.abs.www.dto.auth.LoginRequest;
import com.abs.www.dto.patient.PatientRegisterRequest;

import jakarta.transaction.Transactional;

@Service
public class AuthService {
	 private final UserRepository userRepository;
	 private final PatientRepository patientRepository;
	 private final PasswordEncoder passwordEncoder;
	 private final AuthenticationManager authenticationManager; 
	 private final JwtService jwtService ;
	 public AuthService(UserRepository userRepository, PatientRepository patientRepository, PasswordEncoder passwordEncoder,AuthenticationManager authenticationManager,JwtService jwtService ) {
		 this.userRepository = userRepository;
		 this.patientRepository = patientRepository;
		 this.passwordEncoder = passwordEncoder;
		 this.authenticationManager=authenticationManager;
		 this.jwtService=jwtService;
	 }
	@Transactional
	public void registerPatient(RegistrationRequest request) {
		if(userRepository.existsByEmail(request.email())) {
			throw new EmailAlreadyExistsException("An Account with the email '"+request.email()+"'already exists.");
		}
		User user=new User();
		user.setEmail(request.email());
		user.setPassword(passwordEncoder.encode(request.password()));
		user.setRole(Role.PATIENT);
		user.setEnabled(true);
		User savedUser=userRepository.save(user);
		PatientRegisterRequest patientData =request.patientDetails();
		Patient patient=new Patient();
		patient.setUser(savedUser);
		patient.setName(patientData.name());
		patient.setPhone(patientData.phone());
		patient.setDateOfBirth(patientData.dateOfBirth());
		patient.setGender(patientData.gender());
		patient.setAddress(patientData.address());
		patient.setEmergencyContact(patientData.emergencyContact());
		patient.setBloodGroup(patientData.bloodGroup());
		patient.setStatus("ACTIVE");
		patient.setCreatedAt(OffsetDateTime.now());
		patientRepository.save(patient);
		
	}
	public AuthResponse login(LoginRequest request) {
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.email(),request.password()));
		User user=userRepository.findByEmail(request.email()).orElseThrow();
		String token=jwtService.generateToken(user.getEmail(),user.getRole().name());
		return new AuthResponse(token);
	}
}
