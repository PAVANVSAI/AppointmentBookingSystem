package com.abs.www.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.abs.www.Entity.DoctorAvailability;

public interface DoctorAvailabilityRepository extends JpaRepository<DoctorAvailability,Long> {
	
	List<DoctorAvailability> findByDoctorId(Long doctorId);
	List<DoctorAvailability> findByStatus(String status);
	
	 @Query("""
	           SELECT CASE WHEN COUNT(da) > 0 THEN true ELSE false END
	           FROM DoctorAvailability da
	           WHERE da.availabilityId <> :availabilityId
	           	 AND da.doctorId = :doctorId
	             AND da.date = :date
	             AND da.startTime < :endTime
	             AND da.endTime > :startTime
	           """)
	    boolean existsOverlappingSlot(
	    		@Param("availabilityId") Long id,
	            @Param("doctorId") Long doctorId,
	            @Param("date") LocalDate date,
	            @Param("startTime") LocalTime startTime,
	            @Param("endTime") LocalTime endTime
	    );
	 @Query("""
	           SELECT CASE WHEN COUNT(da) > 0 THEN true ELSE false END
	           FROM DoctorAvailability da
	           WHERE da.doctorId = :doctorId
	             AND da.date = :date
	             AND da.startTime < :endTime
	             AND da.endTime > :startTime
	           """)
	    boolean existsOverLappingSlot(
	            @Param("doctorId") Long doctorId,
	            @Param("date") LocalDate date,
	            @Param("startTime") LocalTime startTime,
	            @Param("endTime") LocalTime endTime
	    );
}
