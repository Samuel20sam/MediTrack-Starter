package com.airtribe.meditrack.service;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.Validator;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Create, read, update and delete doctors, with sorting, filtering and keyword search.
 *
 * <p>Doctors are sorted with {@link Comparator}s built from method references, while patients use
 * {@code Comparable}. A {@code Comparator} lets the same class be sorted in several ways.</p>
 */
public class DoctorService {

    /** Specialization (enum order), then name. */
    public static final Comparator<Doctor> BY_SPECIALIZATION =
            null /* TODO: initialise */;

    /** Cheapest first, then name. */
    public static final Comparator<Doctor> BY_FEE =
            null /* TODO: initialise */;

    private DataStore<Doctor> doctors;
    private DataStore<Appointment> appointments;
    private IdGenerator ids;

    /**
     * Creates the service.
     *
     * @param doctors      where doctors are stored
     * @param appointments read to stop deleting a doctor who has appointments
     * @param ids          hands out doctor IDs
     */
    public DoctorService(DataStore<Doctor> doctors, DataStore<Appointment> appointments, IdGenerator ids) {
        // TODO: implement this constructor
    }

    /**
     * Adds a doctor.
     *
     * @param name              the full name, without "Dr."
     * @param age               the age, at least 23
     * @param phone             a 10-digit mobile number
     * @param email             an email address, or {@code null}
     * @param specialization    the field
     * @param consultationFee   the fee per consultation
     * @param yearsOfExperience years of practice
     * @return the stored doctor with its new ID
     */
    public Doctor addDoctor(String name, int age, String phone, String email, Specialization specialization,
                            double consultationFee, int yearsOfExperience) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DoctorService.addDoctor");
    }

    /**
     * {@return the doctor, or an empty Optional}
     *
     * @param id the doctor ID
     */
    public Optional<Doctor> findDoctor(int id) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DoctorService.findDoctor");
    }

    /**
     * Returns the doctor or throws if the ID is unknown.
     *
     * @param id the doctor ID
     * @return the doctor
     */
    public Doctor getDoctor(int id) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DoctorService.getDoctor");
    }

    /** {@return all doctors, by specialization and then name} */
    public List<Doctor> listDoctors() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DoctorService.listDoctors");
    }

    /**
     * Returns all doctors in the given order.
     *
     * @param order the comparator, for example {@link #BY_FEE}
     * @return a new sorted list
     */
    public List<Doctor> sorted(Comparator<Doctor> order) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DoctorService.sorted");
    }

    /**
     * Doctors of one specialization, cheapest first (a stream filter).
     *
     * @param specialization the field
     * @return the matching doctors
     */
    public List<Doctor> filterBySpecialization(Specialization specialization) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DoctorService.filterBySpecialization");
    }

    /** {@return doctors who accept new appointments, by specialization and then name} */
    public List<Doctor> availableDoctors() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DoctorService.availableDoctors");
    }

    /**
     * Keyword search over name, phone, email and specialization. Every word must match, so
     * "cardio mehta" finds Dr. Mehta in Cardiology.
     *
     * @param query one or more words
     * @return matching doctors, by specialization and then name
     */
    public List<Doctor> searchDoctors(String query) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DoctorService.searchDoctors");
    }

    /**
     * Updates a doctor. A {@code null} argument keeps the current value; an empty email removes it.
     * All new values are validated before anything changes.
     *
     * @param id                the doctor ID
     * @param phone             the new phone, or {@code null}
     * @param email             the new email, {@code ""} to remove it, or {@code null} to keep it
     * @param consultationFee   the new fee, or {@code null}
     * @param yearsOfExperience the new years of practice, or {@code null}
     * @param available         the new availability, or {@code null}
     * @return the updated doctor
     */
    public Doctor updateDoctor(int id, String phone, String email, Double consultationFee,
                               Integer yearsOfExperience, Boolean available) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DoctorService.updateDoctor");
    }

    /**
     * Deletes a doctor. Not allowed while any appointment refers to them; mark the doctor as not
     * available instead.
     *
     * @param id the doctor ID
     * @return the deleted doctor
     */
    public Doctor deleteDoctor(int id) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DoctorService.deleteDoctor");
    }

    /** {@return the number of doctors} */
    public int count() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DoctorService.count");
    }
}
