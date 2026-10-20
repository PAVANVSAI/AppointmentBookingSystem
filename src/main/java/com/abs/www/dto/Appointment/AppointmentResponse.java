package com.abs.www.dto.Appointment;
import com.abs.www.dto.doctor.DoctorSummaryResponse;
import java.time.OffsetDateTime;


public class AppointmentResponse {
	private Long appointmentId;
	private Long patientId;
	private DoctorSummaryResponse dsr;
	private String hospital;
	private String status;
	private OffsetDateTime date;
	private OffsetDateTime startTime;
	private OffsetDateTime endTime;
	private OffsetDateTime bookingDateTime;
	private String paymentStatus;
	public  AppointmentResponse(Long appointmentId,Long patientId,DoctorSummaryResponse dsr,String hospital,String status,OffsetDateTime date,OffsetDateTime startTime,OffsetDateTime endTime,OffsetDateTime bookingDateTime,String paymentStatus) {
		this.patientId=patientId;
		this.appointmentId=appointmentId;
		this.dsr=dsr;
		this.hospital=hospital;
		this.date=date;
		this.startTime=startTime;
		this.endTime=endTime;
		this.status=status;
		this.paymentStatus=paymentStatus;
		this.bookingDateTime=bookingDateTime;
	}
	public Long getAppointmentId() {
		return appointmentId;
	}
	public Long getPatientId() {
		return patientId;
	}
	public String getHospital() {
		return hospital;
	}
	public DoctorSummaryResponse getDoctorSummary() {
		return dsr;
	}
	public String getStatus() {
		return status;
	}
	public OffsetDateTime getDate() {
		return date;
	}
	public OffsetDateTime getStartTime() {
		return startTime;
	}
	public OffsetDateTime getEndTime() {
		return endTime;
	}
	public OffsetDateTime getBookingDateTime() {
		return bookingDateTime;
	}
	public String getPaymentStatus() {
		return paymentStatus;
	}
}
