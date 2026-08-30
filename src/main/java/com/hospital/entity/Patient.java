package com.hospital.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "patients")
public class Patient {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="patient_id")
	  private int patientId;
	    private String name;
	    private int age;
	    private String gender;
	    private String phone;
	    private String email;
	    private String address;
		public Patient(int patientId, String name, int age, String gender, String phone, String email, String address) {
			super();
			this.patientId = patientId;
			this.name = name;
			this.age = age;
			this.gender = gender;
			this.phone = phone;
			this.email = email;
			this.address = address;
		}
		public Patient() {
			super();
		}
		public int getPatientId() {
			return patientId;
		}
		public void setPatientId(int patientId) {
			this.patientId = patientId;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public int getAge() {
			return age;
		}
		public void setAge(int age) {
			this.age = age;
		}
		public String getGender() {
			return gender;
		}
		public void setGender(String gender) {
			this.gender = gender;
		}
		public String getPhone() {
			return phone;
		}
		public void setPhone(String phone) {
			this.phone = phone;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		@Override
		public String toString() {
			return "Patient [patientId=" + patientId + ", name=" + name + ", age=" + age + ", gender=" + gender
					+ ", phone=" + phone + ", email=" + email + ", address=" + address + "]";
		}
	    
	    
}
