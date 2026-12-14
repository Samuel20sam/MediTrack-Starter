package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.util.Validator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A patient: a {@link Person} with allergies, an optional emergency contact and an optional insurance
 * policy.
 *
 * <p><b>Deep versus shallow copy.</b> A patient holds two mutable objects: the allergy list and the
 * {@link EmergencyContact}. {@link #shallowCopy()} uses only {@code Object.clone()}, so the copy shares
 * both with the original: adding an allergy to the copy adds it to the original too. {@link #clone()} is a
 * <b>deep</b> copy: it also copies the list and clones the contact, so the copy is fully independent.</p>
 *
 * <p>Patients sort by name with {@link Comparable}; doctors are sorted with separate {@code Comparator}s
 * instead (see {@code DoctorService}).</p>
 */
public class Patient extends Person implements Cloneable, Comparable<Patient> {

    private static final long serialVersionUID = 1L;

    /**
     * Declared as {@link ArrayList} (which is {@code Serializable}) rather than {@code List}, so the
     * compiler can see the field is safe to serialize. Not final, because {@link #clone()} replaces it.
     */
    private ArrayList<String> allergies = new ArrayList<>();
    private EmergencyContact emergencyContact;
    private String insurancePolicyNumber;

    /**
     * Creates a patient without an email address. Chains to the full constructor.
     *
     * @param id    a positive ID
     * @param name  the full name
     * @param age   the age in years
     * @param phone a 10-digit mobile number
     */
    public Patient(int id, String name, int age, String phone) {
        this(id, name, age, phone, null);
    }

    /**
     * Creates a patient.
     *
     * @param id    a positive ID
     * @param name  the full name
     * @param age   the age in years
     * @param phone a 10-digit mobile number
     * @param email an email address, or {@code null}
     */
    public Patient(int id, String name, int age, String phone, String email) {
        super(id, name, age, phone, email);
    }

    /**
     * Returns the allergies as a <b>read-only view</b>: callers can read the list but cannot change it,
     * so the patient stays in control of its own data.
     *
     * @return the allergies, unmodifiable
     */
    public List<String> getAllergies() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Patient.getAllergies");
    }

    /**
     * Adds an allergy unless it is already listed (ignoring case).
     *
     * @param allergy the allergy, for example "Penicillin"
     */
    public void addAllergy(String allergy) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Patient.addAllergy");
    }

    /**
     * Replaces all allergies. Every entry is validated first, so on error nothing changes.
     *
     * @param newAllergies the new allergies; {@code null} clears them
     */
    public void setAllergies(List<String> newAllergies) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Patient.setAllergies");
    }

    /**
     * Returns the contact object itself. It is deliberately the live object, so the
     * deep-versus-shallow-copy demo can change a copy's contact and show whether the original changed.
     *
     * @return the emergency contact, or {@code null}
     */
    public EmergencyContact getEmergencyContact() {
        return emergencyContact;
    }

    /**
     * Stores a <b>copy</b> of the contact (a defensive copy), so the caller cannot change it later
     * through its own reference.
     *
     * @param emergencyContact the contact, or {@code null} to remove it
     */
    public void setEmergencyContact(EmergencyContact emergencyContact) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Patient.setEmergencyContact");
    }

    /** {@return the insurance policy number, or {@code null} if not insured} */
    public String getInsurancePolicyNumber() {
        return insurancePolicyNumber;
    }

    /**
     * Sets the {@code insurancePolicyNumber} value, after validating it.
     *
     * @param insurancePolicyNumber the policy number; blank or {@code null} removes it
     */
    public void setInsurancePolicyNumber(String insurancePolicyNumber) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Patient.setInsurancePolicyNumber");
    }

    /** {@return true if the patient has an insurance policy} */
    public boolean hasInsurance() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Patient.hasInsurance");
    }

    /** {@return true if the patient is 60 or older} */
    public boolean isSeniorCitizen() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Patient.isSeniorCitizen");
    }

    @Override
    protected String getIdPrefix() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Patient.getIdPrefix");
    }

    @Override
    public String getRole() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Patient.getRole");
    }

    @Override
    public String getSummary() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Patient.getSummary");
    }

    /**
     * <b>Deep copy.</b> {@code super.clone()} copies the fields one by one; the allergy list and the
     * emergency contact are then replaced by copies, so nothing mutable is shared with the original.
     *
     * @return an independent copy with the same ID
     */
    @Override
    public Patient clone() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Patient.clone");
    }

    /**
     * <b>Shallow copy</b>, for comparison only: the copy shares the allergy list and the emergency
     * contact with the original.
     *
     * @return a copy that shares its mutable fields with this patient
     */
    public Patient shallowCopy() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Patient.shallowCopy");
    }

    /** Sorts by name, ignoring case, then by ID. */
    @Override
    public int compareTo(Patient other) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Patient.compareTo");
    }
}
