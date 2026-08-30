package com.hospital.service;

import java.util.List;

import org.hibernate.Session;

import com.hospital.dao.BillingDAO;
import com.hospital.entity.Billing;

public class BillingService {

    private BillingDAO dao = new BillingDAO();

    // INSERT
    public void addBilling(Session os, Billing b) {
        dao.insertBilling(os, b);
    }

    // READ
    public Billing getBilling(Session os, int id) {
        return dao.findBilling(os, id);
    }

    // READ ALL
    public List<Billing> getAllBillings(Session os) {
        return dao.findAllBillings(os);
    }

    // UPDATE
    public void updateBilling(Session os, int id) {
        dao.updateBilling(os, id);
    }

    // DELETE
    public void deleteBilling(Session os, int id) {
        dao.deleteBilling(os, id);
    }
}