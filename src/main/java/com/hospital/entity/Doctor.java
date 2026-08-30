package com.hospital.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "doctors")
public class Doctor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="doctor_id")
	private int doctorid;
	private String name;
	private String specialization;
	private String phone;
	private String email;
	private int experience;
	public Doctor(int doctorid, String name, String specialization, String phone, String email, int experience) {
		super();
		this.doctorid = doctorid;
		this.name = name;
		this.specialization = specialization;
		this.phone = phone;
		this.email = email;
		this.experience = experience;
	}
	public Doctor() {
		super();
	}
	public int getDoctorid() {
		return doctorid;
	}
	public void setDoctorid(int doctorid) {
		this.doctorid = doctorid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSpecialization() {
		return specialization;
	}
	public void setSpecialization(String specialization) {
		this.specialization = specialization;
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
	public int getExperience() {
		return experience;
	}
	public void setExperience(int experience) {
		this.experience = experience;
	}
	@Override
	public String toString() {
		return "Doctor [doctorid=" + doctorid + ", name=" + name + ", specialization=" + specialization + ", phone="
				+ phone + ", email=" + email + ", experience=" + experience + "]";
	}
	
}
