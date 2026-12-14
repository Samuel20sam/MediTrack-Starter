package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.billing.BillingStrategy;
import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.interfaces.Payable;

import java.time.LocalDateTime;
import java.util.List;

/**
 * The bill for an emergency visit: the consultation fee plus a 50% emergency surcharge.
 * Overrides {@link #generateBill()} to add the surcharge line.
 */
public class EmergencyBill extends Bill {

    private static final long serialVersionUID = 1L;

    /**
     * Creates an unpaid emergency bill issued now.
     *
     * @param id              a positive ID
     * @param appointment     the appointment being billed
     * @param billingStrategy how the discount is calculated
     */
    public EmergencyBill(int id, Appointment appointment, BillingStrategy billingStrategy) {
        super(id, appointment, billingStrategy);
    }

    /**
     * Creates an emergency bill with every value given.
     *
     * @param id              a positive ID
     * @param appointment     the appointment being billed
     * @param billingStrategy how the discount is calculated
     * @param issuedAt        when it was issued
     * @param paid            whether it has been paid
     */
    public EmergencyBill(int id, Appointment appointment, BillingStrategy billingStrategy,
                         LocalDateTime issuedAt, boolean paid) {
        super(id, appointment, billingStrategy, issuedAt, paid);
    }

    private double surcharge() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: EmergencyBill.surcharge");
    }

    @Override
    public String getBillType() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: EmergencyBill.getBillType");
    }

    /** The fee plus the surcharge. */
    @Override
    public double calculateAmount() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: EmergencyBill.calculateAmount");
    }

    /** Two lines: the consultation fee and the emergency surcharge. */
    @Override
    public BillSummary generateBill() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: EmergencyBill.generateBill");
    }
}
