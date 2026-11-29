package com.abs.www.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abs.www.Entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment,Long>{
	
}
