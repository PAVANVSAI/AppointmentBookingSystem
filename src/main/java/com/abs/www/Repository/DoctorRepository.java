package com.abs.www.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abs.www.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {

}
