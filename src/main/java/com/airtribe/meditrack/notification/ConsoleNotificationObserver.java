package com.airtribe.meditrack.notification;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.util.DateUtil;

import java.io.PrintStream;

/** Prints a one-line notification for every appointment event, like a text message to the patient. */
public class ConsoleNotificationObserver implements AppointmentObserver {

    private PrintStream out;

    /**
     * Creates the observer.
     *
     * @param out where to print, usually {@code System.out}
     */
    public ConsoleNotificationObserver(PrintStream out) {
        // TODO: implement this constructor
    }

    @Override
    public void onAppointmentEvent(AppointmentEvent event, Appointment appointment) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ConsoleNotificationObserver.onAppointmentEvent");
    }
}
