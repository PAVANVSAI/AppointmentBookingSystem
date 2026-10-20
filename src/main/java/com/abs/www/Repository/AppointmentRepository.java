package com.abs.www.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abs.www.entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
	
}
