package com.abs.www.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abs.www.Entity.HospitalClinic;

public interface HospitalClinicRepository extends JpaRepository<HospitalClinic,Long>{
	Boolean existsByPhone(String phone);
	boolean existsByPhoneAndHospitalIdNot(String phone,Long id);
}
