package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.billing.BillingStrategy;
import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.interfaces.Payable;
import com.airtribe.meditrack.util.Validator;

import java.time.LocalDateTime;
import java.util.List;

/**
 * The bill for a completed consultation: the full consultation fee, minus the billing plan's
 * discount, plus tax.
 *
 * <p>{@link EmergencyBill} and {@link FollowUpBill} extend it and <b>override</b>
 * {@link #generateBill()} and {@link #calculateAmount()}. Code that holds a {@code Bill} or a
 * {@link Payable} reference simply calls {@code generateBill()}, and the JVM runs the version of the
 * actual object (dynamic dispatch). The shared arithmetic is in {@link #buildSummary(List)}, which
 * subclasses cannot change because it is {@code final}.</p>
 *
 * <p>The discount comes from a {@link BillingStrategy} (Strategy pattern), which is chosen separately
 * from the bill type.</p>
 */
public class Bill extends MedicalEntity implements Payable {

    private static final long serialVersionUID = 1L;

    private Appointment appointment;
    private BillingStrategy billingStrategy;
    private LocalDateTime issuedAt;
    private boolean paid;

    /**
     * Creates an unpaid bill issued now.
     *
     * @param id              a positive ID
     * @param appointment     the appointment being billed
     * @param billingStrategy how the discount is calculated
     */
    public Bill(int id, Appointment appointment, BillingStrategy billingStrategy) {
        this(id, appointment, billingStrategy, LocalDateTime.now(), false);
    }

    /**
     * Creates a bill with every value given, as when loading saved data.
     *
     * @param id              a positive ID
     * @param appointment     the appointment being billed
     * @param billingStrategy how the discount is calculated
     * @param issuedAt        when it was issued
     * @param paid            whether it has been paid
     */
    public Bill(int id, Appointment appointment, BillingStrategy billingStrategy, LocalDateTime issuedAt, boolean paid) {
        super(id);
        // TODO: implement this constructor
    }

    /** {@return the appointment being billed} */
    public Appointment getAppointment() {
        return appointment;
    }

    /** {@return the billing plan} */
    public BillingStrategy getBillingStrategy() {
        return billingStrategy;
    }

    /** {@return when the bill was issued} */
    public LocalDateTime getIssuedAt() {
        return issuedAt;
    }

    /** {@return the fee agreed when the appointment was booked} */
    protected final double getConsultationFee() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Bill.getConsultationFee");
    }

    /** {@return "Consultation"; subclasses return their own type} */
    public String getBillType() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Bill.getBillType");
    }

    /** A consultation costs the full fee. */
    @Override
    public double calculateAmount() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Bill.calculateAmount");
    }

    /** One line: the consultation fee. */
    @Override
    public BillSummary generateBill() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Bill.generateBill");
    }

    /**
     * Turns line items into a summary: subtotal, discount from the billing plan, tax, total.
     * {@code final}, so every bill type does the arithmetic the same way.
     *
     * @param lineItems the charges
     * @return the immutable summary
     */
    protected final BillSummary buildSummary(List<BillSummary.LineItem> lineItems) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Bill.buildSummary");
    }

    /**
     * Formats a rate as a whole percentage. {@code Math.round} returns a {@code long}, which is
     * narrowed to {@code int} with a cast.
     *
     * @param rate for example 0.5
     * @return for example "50%"
     */
    protected static String percent(double rate) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Bill.percent");
    }

    @Override
    public boolean isPaid() {
        return paid;
    }

    /** Records the payment. A bill can be paid only once. */
    public void markPaid() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Bill.markPaid");
    }

    @Override
    protected String getIdPrefix() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Bill.getIdPrefix");
    }

    @Override
    public String getSummary() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Bill.getSummary");
    }
}
