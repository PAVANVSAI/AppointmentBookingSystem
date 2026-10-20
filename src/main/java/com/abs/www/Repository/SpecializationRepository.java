package com.abs.www.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abs.www.entity.Specialization;

public interface SpecializationRepository extends JpaRepository<Specialization,Long>{
	
}
