package com.abs.www.Repository;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abs.www.Entity.Patient;

public interface PatientRepository extends JpaRepository<Patient,Long>{
	Optional<Patient> findByUser_Email(String email);
}