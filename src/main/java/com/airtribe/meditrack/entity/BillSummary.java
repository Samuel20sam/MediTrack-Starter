package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.DateUtil;
import com.airtribe.meditrack.util.Validator;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * An <b>immutable</b> snapshot of a bill, produced by {@code generateBill()}.
 *
 * <p>How it is made immutable:</p>
 * <ul>
 *   <li>the class is {@code final}, so no subclass can add mutable state;</li>
 *   <li>every field is {@code private final} and there are no setters;</li>
 *   <li>the line-item list is copied with {@link List#copyOf}, so the caller's list can change later
 *       without affecting this object, and the stored list itself cannot be changed;</li>
 *   <li>the line items are a {@code record}, which is immutable too.</li>
 * </ul>
 * <p>An object that can never change is automatically <b>thread-safe</b>: any number of threads can read
 * it at once without locks.</p>
 */
public final class BillSummary implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * One line on the bill. A record: its fields are final and it gets a constructor, accessors,
     * {@code equals}, {@code hashCode} and {@code toString} automatically.
     *
     * @param description what is charged
     * @param amount      how much, in rupees
     */
    public record LineItem(String description, double amount) implements Serializable {

        /** Compact constructor: checks the values before the fields are set. */
        public LineItem {
            // TODO: implement this constructor
        }
    }

    private int billId;
    private int appointmentId;
    private String patientName;
    private String doctorName;
    private String billType;
    private String billingPlan;
    /** {@code List.copyOf} returns an unmodifiable list that is serializable, though its declared type is not. */
    @SuppressWarnings("serial")
    private List<LineItem> lineItems;
    private double subtotal;
    private double discount;
    private double tax;
    private double total;
    private boolean paid;
    private LocalDateTime issuedAt;

    /**
     * Creates the snapshot. All values are fixed from here on.
     *
     * @param billId        the bill ID
     * @param appointmentId the appointment ID
     * @param patientName   the patient's name
     * @param doctorName    the doctor's display name
     * @param billType      Consultation, Follow-up or Emergency
     * @param billingPlan   the billing strategy's name
     * @param lineItems     the charges (copied)
     * @param subtotal      sum of the line items
     * @param discount      discount from the billing plan
     * @param tax           tax on (subtotal - discount)
     * @param total         amount to pay
     * @param paid          whether it has been paid
     * @param issuedAt      when the bill was issued
     */
    public BillSummary(int billId, int appointmentId, String patientName, String doctorName, String billType,
                       String billingPlan, List<LineItem> lineItems, double subtotal, double discount, double tax,
                       double total, boolean paid, LocalDateTime issuedAt) {
        // TODO: implement this constructor
    }

    /** {@return the bill ID} */
    public int getBillId() {
        return billId;
    }

    /** {@return the appointment ID} */
    public int getAppointmentId() {
        return appointmentId;
    }

    /** {@return the patient's name} */
    public String getPatientName() {
        return patientName;
    }

    /** {@return the doctor's display name} */
    public String getDoctorName() {
        return doctorName;
    }

    /** {@return Consultation, Follow-up or Emergency} */
    public String getBillType() {
        return billType;
    }

    /** {@return the billing plan's name} */
    public String getBillingPlan() {
        return billingPlan;
    }

    /** {@return the charges; the list cannot be changed} */
    public List<LineItem> getLineItems() {
        return lineItems;
    }

    /** {@return the sum of the line items} */
    public double getSubtotal() {
        return subtotal;
    }

    /** {@return the discount} */
    public double getDiscount() {
        return discount;
    }

    /** {@return the tax} */
    public double getTax() {
        return tax;
    }

    /** {@return the amount to pay} */
    public double getTotal() {
        return total;
    }

    /** {@return true if the bill was paid when this snapshot was made} */
    public boolean isPaid() {
        return paid;
    }

    /** {@return when the bill was issued} */
    public LocalDateTime getIssuedAt() {
        return issuedAt;
    }

    /** {@return the bill as a printable receipt} */
    public String toPrintable() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: BillSummary.toPrintable");
    }

    @Override
    public String toString() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: BillSummary.toString");
    }
}
