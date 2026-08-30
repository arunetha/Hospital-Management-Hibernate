package com.hospital.entity;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
@Entity
@Table(name = "appointments")
public class Appointment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "appointment_id")
	 private int appointmentId;
	@ManyToOne
	@JoinColumn(name = "patient_id")
	    private Patient patient;
	@ManyToOne
	@JoinColumn(name = "doctor_id")
	private Doctor doctor;
	@Column(name = "appointment_date")
	    private LocalDate appointmentDate;
	@Column(name = "appointment_time")
	    private LocalTime appointmentTime;
	    private String status;
	    public Appointment(int appointmentId, LocalDate appointmentDate, LocalTime appointmentTime, String status) {
			super();
			this.appointmentId = appointmentId;
			this.appointmentDate = appointmentDate;
			this.appointmentTime = appointmentTime;
			this.status = status;
		}
		
		public Appointment(int appointmentId, Patient patient, Doctor doctor, LocalDate appointmentDate,
				LocalTime appointmentTime, String status) {
			super();
			this.appointmentId = appointmentId;
			this.patient = patient;
			this.doctor = doctor;
			this.appointmentDate = appointmentDate;
			this.appointmentTime = appointmentTime;
			this.status = status;
		}

		public Appointment() {
			super();
		}
		public int getAppointmentId() {
			return appointmentId;
		}
		public Patient getPatient() {
			return patient;
		}

		public void setPatient(Patient patient) {
			this.patient = patient;
		}

		public Doctor getDoctor() {
			return doctor;
		}

		public void setDoctor(Doctor doctor) {
			this.doctor = doctor;
		}

		public void setAppointmentId(int appointmentId) {
			this.appointmentId = appointmentId;
		}
		
		public LocalDate getAppointmentDate() {
			return appointmentDate;
		}
		public void setAppointmentDate(LocalDate appointmentDate) {
			this.appointmentDate = appointmentDate;
		}
		public LocalTime getAppointmentTime() {
			return appointmentTime;
		}
		public void setAppointmentTime(LocalTime appointmentTime) {
			this.appointmentTime = appointmentTime;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		@Override
		public String toString() {
			return "Appointment [appointmentId=" + appointmentId + ", patient=" + patient + ", doctor=" + doctor
					+ ", appointmentDate=" + appointmentDate + ", appointmentTime=" + appointmentTime + ", status="
					+ status + "]";
		}
	    
}
