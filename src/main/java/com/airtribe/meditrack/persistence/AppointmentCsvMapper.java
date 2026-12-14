package com.airtribe.meditrack.persistence;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.AppointmentType;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.DateUtil;
import com.airtribe.meditrack.util.Validator;

import java.util.Map;

/**
 * Reads and writes {@code appointments.csv}. The file stores patient and doctor IDs; when reading,
 * they are turned back into the real objects, so the patients and doctors must be read first.
 */
public class AppointmentCsvMapper extends CsvMapper<Appointment> {

    private Map<Integer, Patient> patientsById;
    private Map<Integer, Doctor> doctorsById;

    /**
     * Creates the mapper.
     *
     * @param patientsById the patients already read, by ID
     * @param doctorsById  the doctors already read, by ID
     */
    public AppointmentCsvMapper(Map<Integer, Patient> patientsById, Map<Integer, Doctor> doctorsById) {
        // TODO: implement this constructor
    }

    @Override
    protected String[] header() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentCsvMapper.header");
    }

    @Override
    protected String[] toFields(Appointment appointment) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentCsvMapper.toFields");
    }

    @Override
    protected Appointment fromFields(String[] f) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentCsvMapper.fromFields");
    }
}
