package com.abs.www.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abs.www.Entity.Appointment;
import com.abs.www.Entity.AppointmentStatus;

public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
	List<Appointment> findByPatientId(Long patientId);
	List<Appointment> findByAvailabilityId(Long availabilityId);
	List<Appointment> findByStatus(AppointmentStatus Status);
	boolean existsByAvailabilityIdAndStatusIn(Long availabilityId,List<AppointmentStatus> statuses);
}
