package com.abs.www.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abs.www.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient,Long>{
	
}
