package com.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


import com.hospital.entity.Appointment;
import com.hospital.entity.Billing;
import com.hospital.entity.Doctor;
import com.hospital.entity.Patient;


public class HibernateUtil {
	public static SessionFactory sF=null;
	
	
	public static SessionFactory getSessionFactory() {
		if(sF==null) {
		Configuration cfg=new Configuration();
		cfg.configure(); 	
		cfg.addAnnotatedClass(Patient.class);
		cfg.addAnnotatedClass(Doctor.class);
		cfg.addAnnotatedClass(Appointment.class);
		cfg.addAnnotatedClass(Billing.class);
		sF= cfg.buildSessionFactory();
		return sF;
		}else {
			return sF;
		}
		
	}
}
