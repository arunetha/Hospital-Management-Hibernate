package com.hospital.service;

import java.util.List;

import org.hibernate.Session;

import com.hospital.dao.AppointmentDAO;
import com.hospital.entity.Appointment;

public class AppointmentService {
	// READ ALL
	public List<Appointment> getAllAppointments(Session os) {

	    return dao.findAllAppointments(os);
	}
	

    private AppointmentDAO dao = new AppointmentDAO();

    // INSERT
    public void addAppointment(Session os, Appointment a) {
        dao.insertAppointment(os, a);
    }

    // READ
    public Appointment getAppointment(Session os, int id) {
        return dao.findAppointment(os, id);
    }

    // UPDATE
    public void updateAppointment(Session os, int id) {
        dao.updateAppointment(os, id);
    }

    // DELETE
    public void deleteAppointment(Session os, int id) {
        dao.deleteAppointment(os, id);
    }
}