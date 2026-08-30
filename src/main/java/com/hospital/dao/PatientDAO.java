package com.hospital.dao;

import java.util.List;

import org.hibernate.Session;

import com.hospital.entity.Patient;

public class PatientDAO {

    // INSERT
    public void insertPatient(Session os, Patient p) {
        os.persist(p);
    }

    // READ
    public Patient findPatient(Session os, int id) {
        return os.find(Patient.class, id);
    }

    // UPDATE
    public void updatePatient(Session os, int id) {

        Patient p = os.find(Patient.class, id);

        if (p != null) {
            p.setAge(25);
            p.setAddress("Hyderabad");
        }
    }

    // DELETE
    public void deletePatient(Session os, int id) {

        Patient p = os.find(Patient.class, id);

        if (p != null) {
            os.remove(p);
        }
    }
 // READ ALL
    public List<Patient> findAllPatients(Session os) {

        return os.createQuery(
                "from Patient",
                Patient.class
        ).getResultList();
    }
}