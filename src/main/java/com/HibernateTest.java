package com;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.hospital.dao.AppointmentDAO;
import com.hospital.dao.BillingDAO;
import com.hospital.dao.DoctorDAO;
import com.hospital.dao.PatientDAO;
import com.hospital.entity.Appointment;
import com.hospital.entity.Billing;
import com.hospital.entity.Doctor;
import com.hospital.entity.Patient;
import com.hospital.service.AppointmentService;
import com.hospital.service.BillingService;
import com.hospital.service.DoctorService;
import com.hospital.service.PatientService;
import com.util.HibernateUtil;

import com.hospital.dao.PatientDAO;
import com.hospital.entity.Patient;
import com.util.HibernateUtil;

public class HibernateTest {

    public static void main(String[] args) {

        SessionFactory sf = HibernateUtil.getSessionFactory();

        Session os = sf.openSession();
        os.beginTransaction();
     // PATIENT
        PatientService patientService = new PatientService();

        List<Patient> patients =
                patientService.getAllPatients(os);

        System.out.println("ALL PATIENTS:");

        for (Patient p : patients) {
            System.out.println(p);
        }


        // DOCTOR
        DoctorService doctorService = new DoctorService();

        List<Doctor> doctors =
                doctorService.getAllDoctors(os);

        System.out.println("ALL DOCTORS:");

        for (Doctor d : doctors) {
            System.out.println(d);
        }


        // APPOINTMENT
        AppointmentService appointmentService =
                new AppointmentService();

        List<Appointment> appointments =
                appointmentService.getAllAppointments(os);

        System.out.println("ALL APPOINTMENTS:");

        for (Appointment a : appointments) {
            System.out.println(a);
        }


        // BILLING
        BillingService billingService =
                new BillingService();

        List<Billing> billings =
                billingService.getAllBillings(os);

        System.out.println("ALL BILLINGS:");

        for (Billing b : billings) {
            System.out.println(b);
        }
        List<Patient> patient = os.createQuery(
                "from Patient",
                Patient.class
        ).getResultList();

        System.out.println("ALL PATIENTS:");

        for (Patient p : patient) {
            System.out.println(p);
        }
        List<Patient> pat = os.createQuery(
                "from Patient p where p.age > 20",
                Patient.class
        ).getResultList();

        System.out.println("PATIENTS AGE > 20:");

        for (Patient p : pat) {
            System.out.println(p);
        }
        List<Patient> p1 = os.createQuery(
                "from Patient p where p.name like 'A%'",
                Patient.class
        ).getResultList();

        System.out.println("PATIENTS NAME STARTING WITH A:");

        for (Patient p : p1) {
            System.out.println(p);
        }
        List<Patient> p2 = os.createQuery(
                "from Patient p where p.age > 20 and p.gender = 'male'",
                Patient.class
        ).getResultList();

        System.out.println("MALE PATIENTS AGE > 20:");

        for (Patient p : p2) {
            System.out.println(p);
        }
        List<Patient> p3 = os.createQuery(
                "from Patient p where p.age < 18 or p.age > 25",
                Patient.class
        ).getResultList();

        System.out.println("PATIENTS AGE < 18 OR AGE > 25:");

        for (Patient p : p3) {
            System.out.println(p);
        }
        
        int age = 20;

        List<Patient> p4 = os.createQuery(
                "from Patient p where p.age > :age",
                Patient.class
        )
        .setParameter("age", age)
        .getResultList();

        System.out.println("PATIENTS AGE > " + age + ":");

        for (Patient p : p4) {
            System.out.println(p);
        }
        List<Object[]> result = os.createQuery(
                "select p.name, p.age from Patient p",
                Object[].class
        ).getResultList();

        System.out.println("PATIENT NAME AND AGE:");

        for (Object[] row : result) {
            System.out.println("Name: " + row[0] + ", Age: " + row[1]);
        }
        List<Patient> sortedPatients = os.createQuery(
                "from Patient p order by p.age asc",
                Patient.class
        ).getResultList();

        System.out.println("PATIENTS ORDER BY AGE:");

        for (Patient p : sortedPatients) {
            System.out.println(p);
        }
        List<Patient> sp = os.createQuery(
                "from Patient p order by p.age desc",
                Patient.class
        ).getResultList();

        System.out.println("PATIENTS ORDER BY AGE DESC:");

        for (Patient p : sp) {
            System.out.println(p);
        }
        List<Patient> sortedPatientsDesc = os.createQuery(
                "from Patient p order by p.age desc",
                Patient.class
        ).getResultList();

        System.out.println("PATIENTS ORDER BY AGE DESC:");

        for (Patient p : sortedPatientsDesc) {
            System.out.println(p);
        }
        Long patientCount = os.createQuery(
                "select count(p) from Patient p",
                Long.class
        ).getSingleResult();

        System.out.println("TOTAL PATIENTS: " + patientCount);
        
        Double averageAge = os.createQuery(
                "select avg(p.age) from Patient p",
                Double.class
        ).getSingleResult();

        System.out.println("AVERAGE PATIENT AGE: " + averageAge);
        
     // 1. AVERAGE AGE
        Double aa = os.createQuery(
                "select avg(p.age) from Patient p",
                Double.class
        ).getSingleResult();

        System.out.println("AVERAGE PATIENT AGE: " + aa);


        // 2. MAXIMUM AGE
        Integer maxAge = os.createQuery(
                "select max(p.age) from Patient p",
                Integer.class
        ).getSingleResult();

        System.out.println("MAX PATIENT AGE: " + maxAge);


        // 3. MINIMUM AGE
        Integer minAge = os.createQuery(
                "select min(p.age) from Patient p",
                Integer.class
        ).getSingleResult();

        System.out.println("MIN PATIENT AGE: " + minAge);


        // 4. TOTAL AGE
        Long totalAge = os.createQuery(
                "select sum(p.age) from Patient p",
                Long.class
        ).getSingleResult();

        System.out.println("TOTAL AGE: " + totalAge);


        // 5. COUNT PATIENTS
        Long pc = os.createQuery(
                "select count(p) from Patient p",
                Long.class
        ).getSingleResult();

        System.out.println("TOTAL PATIENTS: " + pc);


        // 6. GROUP BY GENDER
        List<Object[]> genderCount = os.createQuery(
                "select p.gender, count(p) from Patient p group by p.gender",
                Object[].class
        ).getResultList();

        System.out.println("PATIENT COUNT BY GENDER:");

        for (Object[] row : genderCount) {
            System.out.println(
                    "Gender: " + row[0] +
                    ", Count: " + row[1]
            );
        }


        // 7. HAVING
        List<Object[]> genderHaving = os.createQuery(
                "select p.gender, count(p) from Patient p " +
                "group by p.gender having count(p) > 1",
                Object[].class
        ).getResultList();

        System.out.println("GENDERS HAVING MORE THAN 1 PATIENT:");

        for (Object[] row : genderHaving) {
            System.out.println(
                    "Gender: " + row[0] +
                    ", Count: " + row[1]
            );
        }


        // 8. DOCTORS EXPERIENCE > 10
        List<Doctor> experiencedDoctors = os.createQuery(
                "from Doctor d where d.experience > 10",
                Doctor.class
        ).getResultList();

        System.out.println("DOCTORS EXPERIENCE > 10:");

        for (Doctor d : experiencedDoctors) {
            System.out.println(d);
        }


        // 9. DOCTORS ORDER BY EXPERIENCE DESC
        List<Doctor> doctorsByExperience = os.createQuery(
                "from Doctor d order by d.experience desc",
                Doctor.class
        ).getResultList();

        System.out.println("DOCTORS ORDER BY EXPERIENCE DESC:");

        for (Doctor d : doctorsByExperience) {
            System.out.println(d);
        }


        // 10. CONFIRMED APPOINTMENTS
        List<Appointment> confirmedAppointments = os.createQuery(
                "from Appointment a where a.status = 'CONFIRMED'",
                Appointment.class
        ).getResultList();

        System.out.println("CONFIRMED APPOINTMENTS:");

        for (Appointment a : confirmedAppointments) {
            System.out.println(a);
        }


        // 11. BILLINGS TOTAL AMOUNT > 2000
        List<Billing> highBills = os.createQuery(
                "from Billing b where b.totalAmount > 2000",
                Billing.class
        ).getResultList();

        System.out.println("BILLINGS ABOVE 2000:");

        for (Billing b : highBills) {
            System.out.println(b);
        }


        // 12. BILLINGS ORDER BY TOTAL AMOUNT DESC
        List<Billing> billingOrder = os.createQuery(
                "from Billing b order by b.totalAmount desc",
                Billing.class
        ).getResultList();

        System.out.println("BILLINGS ORDER BY TOTAL AMOUNT DESC:");

        for (Billing b : billingOrder) {
            System.out.println(b);
        }
        os.getTransaction().commit();

        os.close();
        sf.close();
    }
    
	private static void finaltest(Session os) {
		// FINAL PROJECT TEST

PatientService patientService = new PatientService();
DoctorService doctorService = new DoctorService();
AppointmentService appointmentService = new AppointmentService();
BillingService billingService = new BillingService();


// ALL PATIENTS

System.out.println("========== ALL PATIENTS ==========");

List<Patient> patients =
		    patientService.getAllPatients(os);

for (Patient p : patients) {
		System.out.println(p);
}


// ALL DOCTORS

System.out.println("========== ALL DOCTORS ==========");

List<Doctor> doctors =
		    doctorService.getAllDoctors(os);

for (Doctor d : doctors) {
		System.out.println(d);
}


// ALL APPOINTMENTS

System.out.println("========== ALL APPOINTMENTS ==========");

List<Appointment> appointments =
		    appointmentService.getAllAppointments(os);

for (Appointment a : appointments) {
		System.out.println(a);
}


// ALL BILLINGS

System.out.println("========== ALL BILLINGS ==========");

List<Billing> billings =
		    billingService.getAllBillings(os);

for (Billing b : billings) {
		System.out.println(b);
}
	}
	private static void patientservice(Session os) {
		// PATIENT CRUD

		    PatientService patientService =
		            new PatientService();


		    // INSERT

		    Patient newPatient = new Patient();

		    newPatient.setName("Kiran");
		    newPatient.setAge(28);
		    newPatient.setGender("Male");
		    newPatient.setPhone("9876543216");
		    newPatient.setEmail("kiran@gmail.com");
		    newPatient.setAddress("Karimnagar");

		    patientService.addPatient(os, newPatient);

		    System.out.println("NEW PATIENT:");
		    System.out.println(newPatient);


		    // READ

		    Patient foundPatient =
		            patientService.getPatient(
		                    os,
		                    newPatient.getPatientId()
		            );

		    System.out.println("READ PATIENT:");
		    System.out.println(foundPatient);


		    // READ ALL

		    List<Patient> patients =
		            patientService.getAllPatients(os);

		    System.out.println("ALL PATIENTS:");

		    for (Patient p : patients) {
		        System.out.println(p);
		    }


		    // UPDATE

		    patientService.updatePatient(
		            os,
		            newPatient.getPatientId()
		    );

		    Patient updatedPatient =
		            patientService.getPatient(
		                    os,
		                    newPatient.getPatientId()
		            );

		    System.out.println("UPDATED PATIENT:");
		    System.out.println(updatedPatient);


		    // DELETE

		    patientService.deletePatient(
		            os,
		            newPatient.getPatientId()
		    );

		    Patient deletedPatient =
		            patientService.getPatient(
		                    os,
		                    newPatient.getPatientId()
		            );

		    System.out.println("AFTER PATIENT DELETE:");
		    System.out.println(deletedPatient);
	}
	private static void doctorservice(Session os) {
		// DOCTOR CRUD

		    DoctorService doctorService =
		            new DoctorService();


		    // INSERT

		    Doctor newDoctor = new Doctor();

		    newDoctor.setName("Dr. Naveen Kumar");
		    newDoctor.setSpecialization("Neurologist");
		    newDoctor.setPhone("9876543215");
		    newDoctor.setEmail("naveen@gmail.com");
		    newDoctor.setExperience(7);

		    doctorService.addDoctor(os, newDoctor);

		    System.out.println("NEW DOCTOR:");
		    System.out.println(newDoctor);


		    // READ

		    Doctor foundDoctor =
		            doctorService.getDoctor(
		                    os,
		                    newDoctor.getDoctorid()
		            );

		    System.out.println("READ DOCTOR:");
		    System.out.println(foundDoctor);


		    // READ ALL

		    List<Doctor> doctors =
		            doctorService.getAllDoctors(os);

		    System.out.println("ALL DOCTORS:");

		    for (Doctor d : doctors) {
		        System.out.println(d);
		    }


		    // UPDATE

		    doctorService.updateDoctor(
		            os,
		            newDoctor.getDoctorid()
		    );

		    Doctor updatedDoctor =
		            doctorService.getDoctor(
		                    os,
		                    newDoctor.getDoctorid()
		            );

		    System.out.println("UPDATED DOCTOR:");
		    System.out.println(updatedDoctor);


		    // DELETE

		    doctorService.deleteDoctor(
		            os,
		            newDoctor.getDoctorid()
		    );

		    Doctor deletedDoctor =
		            doctorService.getDoctor(
		                    os,
		                    newDoctor.getDoctorid()
		            );

		    System.out.println("AFTER DOCTOR DELETE:");
		    System.out.println(deletedDoctor);
	}
	private static void appointmentservice(Session os) {
		// PATIENT SERVICE

		    PatientService patientService = new PatientService();


		    // DOCTOR SERVICE

		    DoctorService doctorService = new DoctorService();


		    // APPOINTMENT INSERT

		    AppointmentService appointmentService =
		            new AppointmentService();

		    Patient patient1 =
		            patientService.getPatient(os, 1);

		    Doctor doctor1 =
		            doctorService.getDoctor(os, 2);

		    Appointment newAppointment =
		            new Appointment();

		    newAppointment.setPatient(patient1);

		    newAppointment.setDoctor(doctor1);

		    newAppointment.setAppointmentDate(
		            LocalDate.of(2026, 9, 10)
		    );

		    newAppointment.setAppointmentTime(
		            LocalTime.of(10, 30)
		    );

		    newAppointment.setStatus("CONFIRMED");

		    appointmentService.addAppointment(
		            os,
		            newAppointment
		    );

		    System.out.println("NEW APPOINTMENT:");
		    System.out.println(newAppointment);


		    // APPOINTMENT UPDATE

		    appointmentService.updateAppointment(
		            os,
		            newAppointment.getAppointmentId()
		    );

		    Appointment updatedAppointment =
		            appointmentService.getAppointment(
		                    os,
		                    newAppointment.getAppointmentId()
		            );

		    System.out.println("UPDATED APPOINTMENT:");
		    System.out.println(updatedAppointment);


		    // APPOINTMENT READ ALL

		    List<Appointment> appointments =
		            appointmentService.getAllAppointments(os);

		    System.out.println("ALL APPOINTMENTS:");

		    for (Appointment a : appointments) {
		        System.out.println(a);
		    }


		    // APPOINTMENT DELETE

		    appointmentService.deleteAppointment(
		            os,
		            newAppointment.getAppointmentId()
		    );

		    Appointment deletedAppointment =
		            appointmentService.getAppointment(
		                    os,
		                    newAppointment.getAppointmentId()
		            );

		    System.out.println("AFTER APPOINTMENT DELETE:");
		    System.out.println(deletedAppointment);
	}
	private static void BillingCurd(Session os) {
		// PATIENT

		    PatientService patientService = new PatientService();

		    Patient patient = patientService.getPatient(os, 1);

		    System.out.println("PATIENT:");
		    System.out.println(patient);

		    List<Patient> patients =
		            patientService.getAllPatients(os);

		    System.out.println("ALL PATIENTS:");

		    for (Patient p : patients) {
		        System.out.println(p);
		    }


		    // DOCTOR

		    DoctorService doctorService = new DoctorService();

		    Doctor doctor = doctorService.getDoctor(os, 2);

		    System.out.println("DOCTOR:");
		    System.out.println(doctor);

		    List<Doctor> doctors =
		            doctorService.getAllDoctors(os);

		    System.out.println("ALL DOCTORS:");

		    for (Doctor d : doctors) {
		        System.out.println(d);
		    }


		    // APPOINTMENT

		    AppointmentService appointmentService =
		            new AppointmentService();

		    Appointment appointment =
		            appointmentService.getAppointment(os, 1);

		    System.out.println("APPOINTMENT:");
		    System.out.println(appointment);

		    List<Appointment> appointments =
		            appointmentService.getAllAppointments(os);

		    System.out.println("ALL APPOINTMENTS:");

		    for (Appointment a : appointments) {
		        System.out.println(a);
		    }


		    // BILLING INSERT

		    BillingService billingService =
		            new BillingService();

		    Billing b = new Billing();

		    b.setPatient(patient);
		    b.setConsultationFee(500);
		    b.setMedicineFee(1000);
		    b.setLabFee(750);

		    b.setTotalAmount(
		            b.getConsultationFee()
		            + b.getMedicineFee()
		            + b.getLabFee()
		    );

		    b.setBillDate(LocalDate.now());

		    billingService.addBilling(os, b);

		    System.out.println("BILLING:");
		    System.out.println(b);


		    // BILLING READ ALL

		    List<Billing> billings =
		            billingService.getAllBillings(os);

		    System.out.println("ALL BILLINGS:");

		    for (Billing bill : billings) {
		        System.out.println(bill);
		    }


		    // BILLING UPDATE

		    billingService.updateBilling(os, b.getBillId());

		    Billing updatedBilling =
		            billingService.getBilling(os, b.getBillId());

		    System.out.println("UPDATED BILLING:");
		    System.out.println(updatedBilling);


		    // BILLING DELETE

		    billingService.deleteBilling(os, b.getBillId());

		    Billing deletedBilling =
		            billingService.getBilling(os, b.getBillId());

		    System.out.println("AFTER DELETE:");
		    System.out.println(deletedBilling);
	}
	private static void  BillingService(Session os) {
		BillingService service = new BillingService();

        Billing billing = service.getBilling(os, 1);

        System.out.println(billing);
	}
	private static void  AppointmentService(Session os) {
		AppointmentService service = new AppointmentService();

        Appointment appointment = service.getAppointment(os, 1);

        System.out.println(appointment);
	}
	private static void DoctorService(Session os) {
		DoctorService service = new DoctorService();

        Doctor doctor = service.getDoctor(os, 1);

        System.out.println(doctor);
	}
	private static void PatientService(Session os) {
		PatientService service = new PatientService();

        // READ
        Patient p = service.getPatient(os, 1);

        System.out.println(p);
	}
	private static void billingdao(Session os) {
		BillingDAO billingDAO = new BillingDAO();

        Billing billing = billingDAO.findBilling(os, 1);

        System.out.println(billing);
	}
	private static void doctordao(Session os) {
		DoctorDAO doctorDAO = new DoctorDAO();

        // READ
        Doctor doctor = doctorDAO.findDoctor(os, 1);

        System.out.println(doctor);
	}
	private static void appointmentdao(Session os) {
		AppointmentDAO appointmentDAO = new AppointmentDAO();

        Appointment appointment = appointmentDAO.findAppointment(os, 1);

        System.out.println(appointment);
	}
	private static void appointmentinsert(Session os) {
		os.beginTransaction();
		    Patient patient1 = os.find(Patient.class, 1);
		    Doctor doctor1 = os.find(Doctor.class, 2);

		    Appointment a1 = new Appointment();

		    a1.setPatient(patient1);
		    a1.setDoctor(doctor1);
		    a1.setAppointmentDate(LocalDate.of(2026, 9, 5));
		    a1.setAppointmentTime(LocalTime.of(10, 30));
		    a1.setStatus("CONFIRMED");

		    os.persist(a1);


		    Patient patient2 = os.find(Patient.class, 2);
		    Doctor doctor2 = os.find(Doctor.class, 2);

		    Appointment a2 = new Appointment();

		    a2.setPatient(patient2);
		    a2.setDoctor(doctor2);
		    a2.setAppointmentDate(LocalDate.of(2026, 9, 6));
		    a2.setAppointmentTime(LocalTime.of(11, 30));
		    a2.setStatus("CONFIRMED");

		    os.persist(a2);
	}
	private static void insert5(Session os) {
		Patient p = new Patient();

		p.setName("Aru");
		p.setAge(22);
		p.setAddress("Jagtial");
		p.setGender("Male");
		p.setEmail("arvind@gmail.com");
		p.setPhone("9652939897");
		PatientDAO dao = new PatientDAO();
		dao.insertPatient(os, p);
	}

	private static void delete4(Session os) {
		Billing b = os.find(Billing.class, 1);

		if (b != null) {
		    os.remove(b);
		}
	}

	private static void update4(Session os) {
		Billing b = os.find(Billing.class, 1);

		if (b != null) {
		    b.setConsultationFee(600);
		    b.setMedicineFee(1200);
		    
		    b.setTotalAmount(
		        b.getConsultationFee()
		        + b.getMedicineFee()
		        + b.getLabFee()
		    );
		}
	}

	private static void read4(Session os) {
		Billing b = os.find(Billing.class, 1);

		System.out.println(b);
	}

	private static void insert4(Session os) {
		Patient patient = os.find(Patient.class, 1);

		Billing b = new Billing();

		b.setPatient(patient);
		b.setConsultationFee(500);
		b.setMedicineFee(1000);
		b.setLabFee(750);

		b.setTotalAmount(
		    b.getConsultationFee()
		    + b.getMedicineFee()
		    + b.getLabFee()
		);

		b.setBillDate(LocalDate.now());

		os.persist(b);
	}

	private static void remove3(Session os) {
		Appointment a = os.find(Appointment.class, 1);

		if (a != null) {
		    os.remove(a);
		}
	}

	private static void updateappointment(Session os) {
		Appointment a = os.find(Appointment.class, 1);

		if (a != null) {
		    a.setStatus("COMPLETED");
		    a.setAppointmentTime(LocalTime.of(11, 30));
		}
	}

	private static void read(Session os) {
		Appointment a = os.find(Appointment.class, 1);
		System.out.println(a);
	}

	private static void insert2(Session os) {
		Patient patient = os.find(Patient.class, 2);
        Doctor doctor = os.find(Doctor.class, 2);

        Appointment a = new Appointment();

        a.setPatient(patient);
        a.setDoctor(doctor);
        a.setAppointmentDate(LocalDate.of(2026, 9, 5));
        a.setAppointmentTime(LocalTime.of(10, 30));
        a.setStatus("CONFIRMED");

        os.persist(a);
	}

	private static void remove1(Session os) {
		Doctor d = os.find(Doctor.class, 1);

		if (d != null) {
		    os.remove(d);
		}
      System.out.println(d);
	}

	private static void update1(Session os) {
		Doctor d = os.find(Doctor.class, 1);
		d.setExperience(15);
        d.setSpecialization("Cardiologist");
        os.persist(d);
	}

	private static void find(Session os) {
		Doctor d = os.find(Doctor.class, 1);
       System.out.println(d);
	}

	private static void insert1(Session os) {
		Doctor d=new Doctor();
	    d.setName("Dr. Rajesh Kumar");
	    d.setSpecialization("Cardiologist");
	    d.setPhone("9876543210");
	    d.setEmail("rajesh@gmail.com");
	    d.setExperience(12);
	    Doctor d1=new Doctor();
	    d1.setName("Dr. Priya Sharma");
	    d1.setSpecialization("Dermatologist");
	    d1.setPhone("9876543211");
	    d1.setEmail("priya@gmail.com");
	    d1.setExperience(8);
	    Doctor d2=new Doctor();
	    d2.setName("Dr. Arjun Reddy");
	    d2.setSpecialization("Orthopedic");
	    d2.setPhone("9876543212");
	    d2.setEmail("arjun@gmail.com");
	    d2.setExperience(10);
	    os.persist(d);
	    os.persist(d1);
	    os.persist(d2);
	}

	private static void remove(Session os) {
		Patient p = os.find(Patient.class, 1);
		if(p!=null) {
		os.remove(p);
		}
	}

	private static void update(Session os) {
		Patient p = os.find(Patient.class, 1);

	        p.setAge(25);
	        p.setAddress("Hyderabad");
		System.out.println(p);
	}

	private static void insert(Session os) {
		Patient p=new Patient();
		p.setName("aru");
		p.setAge(22);
		p.setAddress("jgp");
		p.setGender("male");
		p.setEmail("arvind@gmail.com");
		p.setPhone("9652939897");
		os.persist(p);
	}

}
