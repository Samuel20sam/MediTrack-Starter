package com.airtribe.meditrack.persistence;

import com.airtribe.meditrack.billing.BillFactory;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.DateUtil;
import com.airtribe.meditrack.util.Validator;

import java.util.Map;

/**
 * Reads and writes {@code bills.csv}. Only the facts are stored (appointment, billing plan, issue time,
 * paid); the amounts are recalculated by the bill classes, so they can never disagree with the rules.
 * {@link BillFactory} rebuilds the right bill class from the appointment type.
 */
public class BillCsvMapper extends CsvMapper<Bill> {

    private Map<Integer, Appointment> appointmentsById;

    /**
     * Creates the mapper.
     *
     * @param appointmentsById the appointments already read, by ID
     */
    public BillCsvMapper(Map<Integer, Appointment> appointmentsById) {
        // TODO: implement this constructor
    }

    @Override
    protected String[] header() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: BillCsvMapper.header");
    }

    @Override
    protected String[] toFields(Bill bill) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: BillCsvMapper.toFields");
    }

    @Override
    protected Bill fromFields(String[] f) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: BillCsvMapper.fromFields");
    }
}
