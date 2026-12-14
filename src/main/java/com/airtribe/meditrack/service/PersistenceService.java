package com.airtribe.meditrack.service;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.MedicalEntity;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.persistence.AppointmentCsvMapper;
import com.airtribe.meditrack.persistence.BillCsvMapper;
import com.airtribe.meditrack.persistence.DataSnapshot;
import com.airtribe.meditrack.persistence.DoctorCsvMapper;
import com.airtribe.meditrack.persistence.PatientCsvMapper;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.NotDirectoryException;
import java.nio.file.Path;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Saves and loads all data, in two formats:
 * <ul>
 *   <li><b>CSV</b>: four readable text files ({@code doctors.csv}, {@code patients.csv},
 *       {@code appointments.csv}, {@code bills.csv}) written with {@link CSVUtil};</li>
 *   <li><b>Java serialization</b>: one binary snapshot file written with {@link ObjectOutputStream}.</li>
 * </ul>
 *
 * <p>Loading is <b>all or nothing</b>: every file is read and checked first, and the stores are replaced
 * only when everything is valid. A bad line therefore never leaves the program with half-loaded data.</p>
 *
 * <p>Every stream is opened in {@code try-with-resources}, so it is closed even when reading fails.</p>
 */
public class PersistenceService {

    /**
     * How many objects of each kind were saved or loaded.
     *
     * @param doctors      number of doctors
     * @param patients     number of patients
     * @param appointments number of appointments
     * @param bills        number of bills
     */
    public record DataCounts(int doctors, int patients, int appointments, int bills) {
        @Override
        public String toString() {
            // TODO: implement
            throw new UnsupportedOperationException("TODO: DataCounts.toString");
        }
    }

    private DataStore<Doctor> doctors;
    private DataStore<Patient> patients;
    private DataStore<Appointment> appointments;
    private DataStore<Bill> bills;
    private IdGenerator ids;

    /**
     * Creates the service.
     *
     * @param doctors      the doctor store
     * @param patients     the patient store
     * @param appointments the appointment store
     * @param bills        the bill store
     * @param ids          moved past the highest loaded IDs after a load
     */
    public PersistenceService(DataStore<Doctor> doctors, DataStore<Patient> patients,
                              DataStore<Appointment> appointments, DataStore<Bill> bills, IdGenerator ids) {
        // TODO: implement this constructor
    }

    /** {@return the current number of objects of each kind} */
    public DataCounts currentCounts() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PersistenceService.currentCounts");
    }

    /** {@return true if nothing is stored} */
    public boolean isEmpty() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PersistenceService.isEmpty");
    }

    // ------------------------------------------------------------------ CSV

    /**
     * Writes the four CSV files into a folder, creating it if needed.
     *
     * @param directory the folder
     * @return what was written
     * @throws IOException if a file cannot be written
     */
    public DataCounts saveCsv(Path directory) throws IOException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PersistenceService.saveCsv");
    }

    /**
     * Reads the four CSV files from a folder and replaces all current data. A missing file counts as
     * empty, but at least one file must exist.
     *
     * @param directory the folder
     * @return what was loaded
     * @throws IOException          if the folder or a file cannot be read
     * @throws InvalidDataException if a line is invalid; nothing is changed in that case
     */
    public DataCounts loadCsv(Path directory) throws IOException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PersistenceService.loadCsv");
    }

    private static List<String> readIfPresent(Path file) throws IOException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PersistenceService.readIfPresent");
    }

    private static List<String> orEmpty(List<String> lines) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PersistenceService.orEmpty");
    }

    /** Builds an ID lookup table; rejects duplicate IDs. A generic method for any entity type. */
    private static <T extends MedicalEntity> Map<Integer, T> byId(List<T> items) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PersistenceService.byId");
    }

    // ------------------------------------------------------------------ Serialization

    /**
     * Writes everything into one binary file with Java serialization.
     *
     * @param file the snapshot file
     * @return what was written
     * @throws IOException if the file cannot be written
     */
    public DataCounts saveSnapshot(Path file) throws IOException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PersistenceService.saveSnapshot");
    }

    /**
     * Reads a snapshot written by {@link #saveSnapshot(Path)} and replaces all current data.
     *
     * @param file the snapshot file
     * @return what was loaded
     * @throws IOException          if the file cannot be read
     * @throws InvalidDataException if the file is not a MediTrack snapshot; nothing is changed
     */
    public DataCounts loadSnapshot(Path file) throws IOException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PersistenceService.loadSnapshot");
    }

    // ------------------------------------------------------------------ Shared

    /** Replaces every store. Duplicate IDs are checked before anything changes. */
    private void replaceAll(List<Doctor> doctorList, List<Patient> patientList,
                            List<Appointment> appointmentList, List<Bill> billList) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PersistenceService.replaceAll");
    }
}
