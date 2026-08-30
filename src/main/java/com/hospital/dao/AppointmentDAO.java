package com.hospital.dao;

import java.util.List;

import org.hibernate.Session;

import com.hospital.entity.Appointment;

public class AppointmentDAO {
	// READ ALL
	public List<Appointment> findAllAppointments(Session os) {

	    return os.createQuery(
	            "from Appointment",
	            Appointment.class
	    ).getResultList();
	}
    // INSERT
    public void insertAppointment(Session os, Appointment a) {
        os.persist(a);
    }

    // READ
    public Appointment findAppointment(Session os, int id) {
        return os.find(Appointment.class, id);
    }

    // UPDATE
    public void updateAppointment(Session os, int id) {

        Appointment a = os.find(Appointment.class, id);

        if (a != null) {
            a.setStatus("COMPLETED");
        }
    }

    // DELETE
    public void deleteAppointment(Session os, int id) {

        Appointment a = os.find(Appointment.class, id);

        if (a != null) {
            os.remove(a);
        }
        
    }
}