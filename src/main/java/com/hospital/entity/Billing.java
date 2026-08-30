package com.hospital.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
@Entity
@Table(name = "billing")
public class Billing {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "bill_id")
	private int billId;
	@ManyToOne
	@JoinColumn(name = "patient_id")
	private Patient patient;
	    private double consultationFee;
	    private double medicineFee;
	    private double labFee;
	    private double totalAmount;
	    private LocalDate billDate;
		
		public Billing(int billId, Patient patient, double consultationFee, double medicineFee, double labFee,
				double totalAmount, LocalDate billDate) {
			super();
			this.billId = billId;
			this.patient = patient;
			this.consultationFee = consultationFee;
			this.medicineFee = medicineFee;
			this.labFee = labFee;
			this.totalAmount = totalAmount;
			this.billDate = billDate;
		}
		public Billing() {
			super();
		}
		public int getBillId() {
			return billId;
		}
		public void setBillId(int billId) {
			this.billId = billId;
		}
		
		public Patient getPatient() {
			return patient;
		}
		public void setPatient(Patient patient) {
			this.patient = patient;
		}
		public double getConsultationFee() {
			return consultationFee;
		}
		public void setConsultationFee(double consultationFee) {
			this.consultationFee = consultationFee;
		}
		public double getMedicineFee() {
			return medicineFee;
		}
		public void setMedicineFee(double medicineFee) {
			this.medicineFee = medicineFee;
		}
		public double getLabFee() {
			return labFee;
		}
		public void setLabFee(double labFee) {
			this.labFee = labFee;
		}
		public double getTotalAmount() {
			return totalAmount;
		}
		public void setTotalAmount(double totalAmount) {
			this.totalAmount = totalAmount;
		}
		public LocalDate getBillDate() {
			return billDate;
		}
		public void setBillDate(LocalDate billDate) {
			this.billDate = billDate;
		}
		@Override
		public String toString() {
			return "Billing [billId=" + billId + ", patient=" + patient + ", consultationFee=" + consultationFee
					+ ", medicineFee=" + medicineFee + ", labFee=" + labFee + ", totalAmount=" + totalAmount
					+ ", billDate=" + billDate + "]";
		}
	    
}
