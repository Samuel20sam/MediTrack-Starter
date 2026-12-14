package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.DateUtil;
import com.airtribe.meditrack.util.Validator;

import java.time.LocalDateTime;

/**
 * A booked visit: which patient sees which doctor, when, what kind of visit, why, and its status.
 *
 * <p>The consultation fee is copied from the doctor when the appointment is created, so a later fee
 * change does not alter appointments that are already booked.</p>
 *
 * <p>{@link #clone()} is a <b>deep copy</b>: the patient and doctor objects inside are cloned too.
 * {@link #shallowCopy()} shares them, for comparison.</p>
 */
public class Appointment extends MedicalEntity implements Cloneable {

    private static final long serialVersionUID = 1L;

    /** Not final, because {@link #clone()} replaces it with a copy. */
    private Patient patient;
    /** Not final, because {@link #clone()} replaces it with a copy. */
    private Doctor doctor;
    private LocalDateTime dateTime;
    private AppointmentType type;
    private String reason;
    private double consultationFee;
    /**
     * {@code volatile}: the background reminder thread reads the status while the console thread
     * changes it, and {@code volatile} makes every change visible to the other thread at once.
     */
    private volatile AppointmentStatus status;

    /**
     * Creates a new PENDING appointment with the doctor's current fee.
     *
     * @param id       a positive ID
     * @param patient  the patient
     * @param doctor   the doctor
     * @param dateTime the start time
     * @param type     the kind of visit
     * @param reason   the reason or symptoms
     */
    public Appointment(int id, Patient patient, Doctor doctor, LocalDateTime dateTime,
                       AppointmentType type, String reason) {
        this(id, patient, doctor, dateTime, type, reason, feeOf(doctor), AppointmentStatus.PENDING);
    }

    /**
     * Creates an appointment with every value given, as when loading saved data. The start time is not
     * checked against the clock here, because saved appointments may be in the past; new bookings are
     * checked by {@code AppointmentService}.
     *
     * @param id              a positive ID
     * @param patient         the patient
     * @param doctor          the doctor
     * @param dateTime        the start time
     * @param type            the kind of visit
     * @param reason          the reason or symptoms
     * @param consultationFee the fee agreed at booking
     * @param status          the current status
     */
    public Appointment(int id, Patient patient, Doctor doctor, LocalDateTime dateTime, AppointmentType type,
                       String reason, double consultationFee, AppointmentStatus status) {
        super(id);
        // TODO: implement this constructor
    }

    /** Helper for the constructor chain: {@code this(...)} must be the first statement, so no {@code if} before it. */
    private static double feeOf(Doctor doctor) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Appointment.feeOf");
    }

    /** {@return the patient} */
    public Patient getPatient() {
        return patient;
    }

    /** {@return the doctor} */
    public Doctor getDoctor() {
        return doctor;
    }

    /** {@return the start time} */
    public LocalDateTime getDateTime() {
        return dateTime;
    }

    /** {@return the kind of visit} */
    public AppointmentType getType() {
        return type;
    }

    /** {@return the reason or symptoms} */
    public String getReason() {
        return reason;
    }

    /** {@return the fee agreed when the appointment was booked} */
    public double getConsultationFee() {
        return consultationFee;
    }

    /** {@return the current status} */
    public AppointmentStatus getStatus() {
        return status;
    }

    /**
     * Moves the appointment to a new status, if {@link AppointmentStatus#canMoveTo} allows it.
     *
     * @param next the new status
     */
    public void changeStatus(AppointmentStatus next) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Appointment.changeStatus");
    }

    @Override
    protected String getIdPrefix() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Appointment.getIdPrefix");
    }

    @Override
    public String getSummary() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Appointment.getSummary");
    }

    /**
     * <b>Deep copy:</b> the patient (itself deep-copied) and the doctor are cloned too, so changing the
     * copy's patient never changes the original. The other fields are immutable and can be shared.
     *
     * @return an independent copy with the same ID
     */
    @Override
    public Appointment clone() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Appointment.clone");
    }

    /**
     * <b>Shallow copy</b>, for comparison only: the copy points to the same patient and doctor objects.
     *
     * @return a copy that shares its patient and doctor with this appointment
     */
    public Appointment shallowCopy() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Appointment.shallowCopy");
    }
}
