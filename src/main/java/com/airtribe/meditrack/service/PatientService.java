package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.EmergencyContact;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.Validator;

import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Create, read, update and delete patients, and search them.
 *
 * <p><b>Overloading:</b> {@code searchPatient} has four versions. The compiler picks one from the
 * argument types: an {@code int} ID, a {@code String} name, two {@code int}s for an age range, or a
 * {@link Predicate} for any custom rule. (Age uses a range because {@code searchPatient(int)} is
 * already the ID search; an exact age is a range with min = max.)</p>
 */
public class PatientService {

    private DataStore<Patient> patients;
    private DataStore<Appointment> appointments;
    private IdGenerator ids;

    /**
     * Creates the service.
     *
     * @param patients     where patients are stored
     * @param appointments read to stop deleting a patient who has appointments
     * @param ids          hands out patient IDs
     */
    public PatientService(DataStore<Patient> patients, DataStore<Appointment> appointments, IdGenerator ids) {
        // TODO: implement this constructor
    }

    /**
     * Registers a patient without an email address.
     *
     * @param name  the full name
     * @param age   the age in years
     * @param phone a 10-digit mobile number
     * @return the stored patient with its new ID
     */
    public Patient registerPatient(String name, int age, String phone) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PatientService.registerPatient");
    }

    /**
     * Registers a patient.
     *
     * @param name  the full name
     * @param age   the age in years
     * @param phone a 10-digit mobile number
     * @param email an email address, or {@code null}
     * @return the stored patient with its new ID
     */
    public Patient registerPatient(String name, int age, String phone, String email) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PatientService.registerPatient");
    }

    /**
     * Search by ID.
     *
     * @param id the patient ID
     * @return the patient, or an empty Optional
     */
    public Optional<Patient> searchPatient(int id) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PatientService.searchPatient");
    }

    /**
     * Search by name: every patient whose name contains the text, ignoring case.
     *
     * @param name the name or part of it
     * @return matching patients sorted by name
     */
    public List<Patient> searchPatient(String name) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PatientService.searchPatient");
    }

    /**
     * Search by age: every patient aged {@code minAge} to {@code maxAge}, both included.
     *
     * @param minAge the youngest age
     * @param maxAge the oldest age
     * @return matching patients sorted by name
     */
    public List<Patient> searchPatient(int minAge, int maxAge) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PatientService.searchPatient");
    }

    /**
     * Search with any rule, given as a lambda, for example {@code p -> p.hasInsurance()}.
     *
     * @param condition the rule
     * @return matching patients sorted by name
     */
    public List<Patient> searchPatient(Predicate<Patient> condition) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PatientService.searchPatient");
    }

    /**
     * Returns the patient or throws if the ID is unknown.
     *
     * @param id the patient ID
     * @return the patient
     */
    public Patient getPatient(int id) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PatientService.getPatient");
    }

    /** {@return all patients sorted by name} */
    public List<Patient> listPatients() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PatientService.listPatients");
    }

    /**
     * Updates the main details. A {@code null} argument keeps the current value; an empty email removes
     * it. All new values are validated before anything changes, so a bad value leaves the patient as it
     * was.
     *
     * @param id    the patient ID
     * @param name  the new name, or {@code null}
     * @param age   the new age, or {@code null}
     * @param phone the new phone, or {@code null}
     * @param email the new email, {@code ""} to remove it, or {@code null} to keep it
     * @return the updated patient
     */
    public Patient updatePatient(int id, String name, Integer age, String phone, String email) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PatientService.updatePatient");
    }

    /**
     * Sets or removes the insurance policy.
     *
     * @param id     the patient ID
     * @param policy the policy number; blank removes it
     * @return the updated patient
     */
    public Patient updateInsurance(int id, String policy) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PatientService.updateInsurance");
    }

    /**
     * Replaces the allergies.
     *
     * @param id        the patient ID
     * @param allergies the new list; empty clears it
     * @return the updated patient
     */
    public Patient updateAllergies(int id, List<String> allergies) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PatientService.updateAllergies");
    }

    /**
     * Sets or removes the emergency contact.
     *
     * @param id      the patient ID
     * @param contact the contact, or {@code null} to remove it
     * @return the updated patient
     */
    public Patient updateEmergencyContact(int id, EmergencyContact contact) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PatientService.updateEmergencyContact");
    }

    /**
     * Deletes a patient. Not allowed while any appointment refers to them, so the appointment history
     * always points to a real patient.
     *
     * @param id the patient ID
     * @return the deleted patient
     */
    public Patient deletePatient(int id) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PatientService.deletePatient");
    }

    /** {@return the number of patients} */
    public int count() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PatientService.count");
    }
}
