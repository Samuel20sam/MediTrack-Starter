package com.airtribe.meditrack.persistence;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.util.Validator;

/** Reads and writes {@code doctors.csv}. */
public class DoctorCsvMapper extends CsvMapper<Doctor> {

    /** Creates the mapper. */
    public DoctorCsvMapper() {
    }

    @Override
    protected String[] header() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DoctorCsvMapper.header");
    }

    @Override
    protected String[] toFields(Doctor doctor) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DoctorCsvMapper.toFields");
    }

    @Override
    protected Doctor fromFields(String[] f) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: DoctorCsvMapper.fromFields");
    }
}
