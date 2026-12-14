package com.airtribe.meditrack.persistence;

import com.airtribe.meditrack.entity.EmergencyContact;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.util.Validator;

/**
 * Reads and writes {@code patients.csv}. The allergies share one column, separated by {@code ;}. The
 * emergency contact takes three columns, all empty when there is none.
 */
public class PatientCsvMapper extends CsvMapper<Patient> {

    /** Creates the mapper. */
    public PatientCsvMapper() {
    }

    @Override
    protected String[] header() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PatientCsvMapper.header");
    }

    @Override
    protected String[] toFields(Patient patient) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PatientCsvMapper.toFields");
    }

    @Override
    protected Patient fromFields(String[] f) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: PatientCsvMapper.fromFields");
    }
}
