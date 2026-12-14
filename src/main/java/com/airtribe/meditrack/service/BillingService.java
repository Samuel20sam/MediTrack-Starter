package com.airtribe.meditrack.service;

import com.airtribe.meditrack.billing.BillFactory;
import com.airtribe.meditrack.billing.BillingStrategy;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.Validator;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Creates bills for completed appointments and records payments.
 *
 * <p>The bill class comes from {@link BillFactory} (Factory pattern) and the discount from a
 * {@link BillingStrategy} (Strategy pattern).</p>
 */
public class BillingService {

    private DataStore<Bill> bills;
    private AppointmentService appointmentService;
    private IdGenerator ids;

    /**
     * Creates the service.
     *
     * @param bills              where bills are stored
     * @param appointmentService looks up appointments
     * @param ids                hands out bill IDs
     */
    public BillingService(DataStore<Bill> bills, AppointmentService appointmentService, IdGenerator ids) {
        // TODO: implement this constructor
    }

    /**
     * Bills a completed appointment with the plan that gives the patient the largest discount.
     *
     * @param appointmentId the appointment ID
     * @return the stored bill
     * @throws AppointmentNotFoundException if no appointment has this ID
     */
    public Bill generateBill(int appointmentId) throws AppointmentNotFoundException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: BillingService.generateBill");
    }

    /**
     * Bills a completed appointment with a chosen plan. Rules: the appointment is COMPLETED, it has no
     * bill yet, and the plan applies to the patient.
     *
     * @param appointmentId the appointment ID
     * @param strategy      the billing plan
     * @return the stored bill
     * @throws AppointmentNotFoundException if no appointment has this ID
     */
    public synchronized Bill generateBill(int appointmentId, BillingStrategy strategy)
            throws AppointmentNotFoundException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: BillingService.generateBill");
    }

    /**
     * Returns the bill or throws if the ID is unknown.
     *
     * @param billId the bill ID
     * @return the bill
     */
    public Bill getBill(int billId) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: BillingService.getBill");
    }

    /**
     * {@return its bill, or an empty Optional}
     *
     * @param appointmentId the appointment ID
     */
    public Optional<Bill> findBillForAppointment(int appointmentId) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: BillingService.findBillForAppointment");
    }

    /**
     * Records a payment.
     *
     * @param billId the bill ID
     * @return the bill
     */
    public synchronized Bill markPaid(int billId) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: BillingService.markPaid");
    }

    /** {@return all bills, by ID} */
    public List<Bill> listBills() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: BillingService.listBills");
    }

    /** {@return the number of bills} */
    public int count() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: BillingService.count");
    }
}
