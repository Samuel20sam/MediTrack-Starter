package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.Validator;

import java.util.List;

/**
 * A doctor: a {@link Person} with a specialization, a consultation fee, years of experience and an
 * availability flag.
 *
 * <p>Shows inheritance ({@code extends Person}), constructor chaining ({@code this(...)} and
 * {@code super(...)}), and overriding with {@code @Override}, sometimes extending the parent version
 * with {@code super.method()}.</p>
 */
public class Doctor extends Person implements Cloneable {

    private static final long serialVersionUID = 1L;

    private Specialization specialization;
    private double consultationFee;
    private int yearsOfExperience;
    private boolean available;

    /**
     * Creates a doctor with no email and no recorded experience. Chains to the full constructor.
     *
     * @param id              a positive ID
     * @param name            the full name, without "Dr."
     * @param age             the age, at least 23
     * @param phone           a 10-digit mobile number
     * @param specialization  the field
     * @param consultationFee the fee per consultation
     */
    public Doctor(int id, String name, int age, String phone, Specialization specialization, double consultationFee) {
        this(id, name, age, phone, null, specialization, consultationFee, 0);
    }

    /**
     * Creates a doctor. New doctors are available for appointments.
     *
     * @param id                a positive ID
     * @param name              the full name, without "Dr."
     * @param age               the age, at least 23
     * @param phone             a 10-digit mobile number
     * @param email             an email address, or {@code null}
     * @param specialization    the field
     * @param consultationFee   the fee per consultation
     * @param yearsOfExperience years of practice, at most (age - 23)
     */
    public Doctor(int id, String name, int age, String phone, String email,
                  Specialization specialization, double consultationFee, int yearsOfExperience) {
        super(id, name, age, phone, email);
        // TODO: implement this constructor
    }

    private static void requireDoctorAge(int age) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Doctor.requireDoctorAge");
    }

    /** {@return the field} */
    public Specialization getSpecialization() {
        return specialization;
    }

    /**
     * Sets the {@code specialization} value, after validating it.
     *
     * @param specialization the new field
     */
    public void setSpecialization(Specialization specialization) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Doctor.setSpecialization");
    }

    /** {@return the fee per consultation in rupees} */
    public double getConsultationFee() {
        return consultationFee;
    }

    /**
     * Changes the fee. Appointments already booked keep the fee they were booked with.
     *
     * @param consultationFee the new fee
     */
    public void setConsultationFee(double consultationFee) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Doctor.setConsultationFee");
    }

    /** {@return the years of practice} */
    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    /**
     * Sets the {@code yearsOfExperience} value, after validating it.
     *
     * @param yearsOfExperience the new years of practice
     */
    public void setYearsOfExperience(int yearsOfExperience) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Doctor.setYearsOfExperience");
    }

    /** {@return true if new appointments can be booked with this doctor} */
    public boolean isAvailable() {
        return available;
    }

    /**
     * Opens or closes the doctor's diary for new bookings.
     *
     * @param available false stops new bookings; existing appointments stay
     */
    public void setAvailable(boolean available) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Doctor.setAvailable");
    }

    /**
     * Adds the doctor rules to the parent's age check: at least 23, and old enough for the recorded
     * experience. Then calls {@code super.setAge(age)}.
     */
    @Override
    public void setAge(int age) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Doctor.setAge");
    }

    @Override
    protected String getIdPrefix() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Doctor.getIdPrefix");
    }

    @Override
    public String getRole() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Doctor.getRole");
    }

    @Override
    public String getDisplayName() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Doctor.getDisplayName");
    }

    /** Extends the parent's fields with the specialization, so "cardiology" finds cardiologists. */
    @Override
    public List<String> getSearchableFields() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Doctor.getSearchableFields");
    }

    @Override
    public String getSummary() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Doctor.getSummary");
    }

    /**
     * Returns a copy. Every field is a primitive, a String or an enum, all of which are immutable or
     * copied by value, so the copy from {@code Object.clone()} is already fully independent.
     *
     * @return an independent copy with the same ID
     */
    @Override
    public Doctor clone() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Doctor.clone");
    }
}
