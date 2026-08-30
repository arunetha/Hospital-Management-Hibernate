package com.hospital.service;

import java.util.List;

import org.hibernate.Session;

import com.hospital.dao.DoctorDAO;
import com.hospital.entity.Doctor;

public class DoctorService {

    private DoctorDAO dao = new DoctorDAO();

    // INSERT
    public void addDoctor(Session os, Doctor d) {
        dao.insertDoctor(os, d);
    }

    // READ
    public Doctor getDoctor(Session os, int id) {
        return dao.findDoctor(os, id);
    }

    // UPDATE
    public void updateDoctor(Session os, int id) {
        dao.updateDoctor(os, id);
    }
    public List<Doctor> getAllDoctors(Session os) {

        return dao.findAllDoctors(os);
    }
    // DELETE
    public void deleteDoctor(Session os, int id) {
        dao.deleteDoctor(os, id);
    }
    
}