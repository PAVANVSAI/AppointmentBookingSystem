package com.abs.www.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abs.www.Entity.Doctor;
import com.abs.www.Entity.User;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {
	Optional<Doctor> findByRegistrationNo(String registrationNo);
	Optional<Doctor> findByUser_Email(String email);
	Boolean existsByRegistrationNo(String registrationNo);
	Boolean existsByPhone(String phone);
	Boolean existsByPhoneAndDoctorIdNot(String phone,Long id);
	Optional<Doctor> findByUser(User user);
	List<Doctor> findByStatus(String status);
}
