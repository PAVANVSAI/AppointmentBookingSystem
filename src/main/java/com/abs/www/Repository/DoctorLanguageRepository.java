package com.abs.www.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abs.www.entity.DoctorLanguage;

public interface DoctorLanguageRepository extends JpaRepository<DoctorLanguage,Long> {
	
}
