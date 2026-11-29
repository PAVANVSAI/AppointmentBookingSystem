package com.abs.www.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abs.www.Entity.DoctorLanguage;

public interface DoctorLanguageRepository extends JpaRepository<DoctorLanguage,Long> {
	boolean existsByDoctorIdAndLanguageId(Long id,Long Id);
	List<DoctorLanguage> findAllByDoctorId(Long doctorId);
	Optional<DoctorLanguage> findByDoctorLanguageIdAndDoctorId(Long id,Long Id);
}
