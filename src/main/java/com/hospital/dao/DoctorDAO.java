package com.hospital.dao;

import java.util.List;

import org.hibernate.Session;

import com.hospital.entity.Doctor;

public class DoctorDAO {

    // INSERT
    public void insertDoctor(Session os, Doctor d) {
        os.persist(d);
    }

    // READ
    public Doctor findDoctor(Session os, int id) {
        return os.find(Doctor.class, id);
    }
    public List<Doctor> findAllDoctors(Session os) {

        return os.createQuery(
                "from Doctor",
                Doctor.class
        ).getResultList();
    }
    // UPDATE
    public void updateDoctor(Session os, int id) {

        Doctor d = os.find(Doctor.class, id);

        if (d != null) {
            d.setExperience(15);
            d.setSpecialization("Cardiologist");
        }
    }

    // DELETE
    public void deleteDoctor(Session os, int id) {

        Doctor d = os.find(Doctor.class, id);

        if (d != null) {
            os.remove(d);
        }
    }
}