package com.abs.www.dto.Appointment;

public class AppointmentCancelRequest {
	private String cancellationReason;
	public void setCancellationReason(String cancellationReason) {
		this.cancellationReason=cancellationReason;
	}
	public String getCancellationReason() {
		return cancellationReason;
	}
}
