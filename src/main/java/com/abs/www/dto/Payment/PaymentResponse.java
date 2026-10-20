package com.abs.www.dto.Payment;

import java.math.BigDecimal;
import java.time.OffsetDateTime;


public class PaymentResponse {
	private Long paymentId;
	private Long appointmentId;
	private BigDecimal amount;
	private String paymentMethod;
	private String paymentStatus;
	private String transactionReference;
	private OffsetDateTime paymentDate;
	public PaymentResponse(Long paymentId,Long appointmentId,BigDecimal amount,String paymentMethod,String paymentStatus,String transactionReference,OffsetDateTime paymentDate) {
		this.paymentId=paymentId;
		this.appointmentId=appointmentId;
		this.amount=amount;
		this.paymentMethod=paymentMethod;
		this.paymentStatus=paymentStatus;
		this.transactionReference=transactionReference;
		this.paymentDate=paymentDate;
	}
	public Long getPaymentId() {
		return paymentId;
	}
	public Long getAppointmentId() {
		return appointmentId;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public String getPaymentMethod() {
		return paymentMethod;
	}
	public String getPaymentStatus() {
		return paymentStatus;
	}
	public String getTransactionReference() {
		return transactionReference;
	}
	public OffsetDateTime getPaymentDate() {
		return paymentDate;
	}
}
