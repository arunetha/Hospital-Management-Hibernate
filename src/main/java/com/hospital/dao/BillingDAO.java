package com.hospital.dao;

import java.util.List;

import org.hibernate.Session;

import com.hospital.entity.Billing;

public class BillingDAO {

    // INSERT
    public void insertBilling(Session os, Billing b) {
        os.persist(b);
    }

    // READ
    public Billing findBilling(Session os, int id) {
        return os.find(Billing.class, id);
    }

    // UPDATE
    public void updateBilling(Session os, int id) {

        Billing b = os.find(Billing.class, id);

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

    // DELETE
    public void deleteBilling(Session os, int id) {

        Billing b = os.find(Billing.class, id);

        if (b != null) {
            os.remove(b);
        }
    }
 // READ ALL
    public List<Billing> findAllBillings(Session os) {

        return os.createQuery(
                "from Billing",
                Billing.class
        ).getResultList();
    }
}