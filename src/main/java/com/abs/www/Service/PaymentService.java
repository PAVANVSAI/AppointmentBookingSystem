package com.abs.www.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.abs.www.Entity.Payment;
import com.abs.www.Repository.PaymentRepository;

@Service
public class PaymentService {
	private final PaymentRepository pyr;
	public PaymentService(PaymentRepository pyr) {
		this.pyr=pyr;
	}
	public List<Payment> getAllPayment() {
		return pyr.findAll();
	}
	public Payment getPaymentById(Long id) {
		return pyr.findById(id).orElse(null);
	}
	public Payment createPayment(Payment a) {
		return pyr.save(a);
	}
	public void deleteAppointment(Long id) {
		pyr.deleteById(id);
	}
}
