package com.abs.www.entity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="payment",schema="abs")
public class Payment {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long paymentId;
	@Column(name="appointment_id",nullable=false)
	private Long appointmentId;
	@Column(name="amount",nullable=false)
	private BigDecimal amount;
	@Column(name="payment_method",nullable=false)
	private String paymentMethod;
	@Column(name="payment_status",nullable=false)
	private String paymentStatus;
	@Column(name="transaction_reference",nullable=false)
	private String transactionReference;
	@Column(name="payment_date",nullable=false)
	private OffsetDateTime paymentDate;
	public void setAppointmentId(Long appointmentId) {
		this.appointmentId=appointmentId;
	}
	public void setAmount(BigDecimal amount) {
		this.amount=amount;
	}
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod=paymentMethod;
	}
	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus=paymentStatus;
	}
	public void setTransactionReference(String transactionReference) {
		this.transactionReference=transactionReference;
	}
	public void setPaymentDate(OffsetDateTime paymentDate) {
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
