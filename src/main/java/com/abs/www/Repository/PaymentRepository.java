package com.abs.www.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abs.www.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment,Long>{
	
}
