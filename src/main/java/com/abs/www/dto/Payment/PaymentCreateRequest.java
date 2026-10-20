package com.abs.www.dto.Payment;

public class PaymentCreateRequest {
	private Long appointmentId;
	private String paymentMethod;
	public void setAppointmentId(Long appointmentId) {
		this.appointmentId=appointmentId;
	}
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod=paymentMethod;
	}
	public Long getAppointmentId() {
		return appointmentId;
	}
	public String getPaymentMethod() {
		return paymentMethod;
	}
}
