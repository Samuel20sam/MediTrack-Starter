package com.airtribe.meditrack;

import com.airtribe.meditrack.billing.BillFactory;
import com.airtribe.meditrack.billing.SeniorCitizenBillingStrategy;
import com.airtribe.meditrack.config.AppConfig;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.AppointmentType;
import com.airtribe.meditrack.entity.BillSummary;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.EmergencyContact;
import com.airtribe.meditrack.entity.MedicalEntity;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.entity.Person;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.interfaces.Payable;

import java.io.PrintStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Menu option 8: shows the core Java ideas of the project on small sample objects, so each one can be
 * seen working in a few lines of output. The sample objects use IDs 1 to 8 and are never stored, so
 * they do not touch the clinic's data or its ID counters.
 */
public final class ConceptsDemo {

    private ConceptsDemo() {
    }

    /**
     * Runs every demonstration.
     *
     * @param out where to print
     */
    public static void run(PrintStream out) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ConceptsDemo.run");
    }

    private static void heading(PrintStream out, String title) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ConceptsDemo.heading");
    }
}
