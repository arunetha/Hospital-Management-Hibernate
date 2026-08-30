package com.hospital.service;

import java.util.List;

import org.hibernate.Session;

import com.hospital.dao.PatientDAO;
import com.hospital.entity.Patient;

public class PatientService {

    private PatientDAO dao = new PatientDAO();
 // READ ALL
    public List<Patient> getAllPatients(Session os) {

        return dao.findAllPatients(os);
    }
    // INSERT
    public void addPatient(Session os, Patient p) {
        dao.insertPatient(os, p);
    }

    // READ
    public Patient getPatient(Session os, int id) {
        return dao.findPatient(os, id);
    }

    // UPDATE
    public void updatePatient(Session os, int id) {
        dao.updatePatient(os, id);
    }

    // DELETE
    public void deletePatient(Session os, int id) {
        dao.deletePatient(os, id);
    }
}