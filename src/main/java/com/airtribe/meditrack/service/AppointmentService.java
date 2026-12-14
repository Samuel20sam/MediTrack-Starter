package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.AppointmentType;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.notification.AppointmentEvent;
import com.airtribe.meditrack.notification.AppointmentObserver;
import com.airtribe.meditrack.util.AIHelper;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.DateUtil;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.Validator;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Books appointments and moves them through their life cycle (confirm, complete, cancel).
 *
 * <p>It is the <b>subject</b> of the Observer pattern: after every booking or status change it calls each
 * registered {@link AppointmentObserver}. The observer list is a {@link CopyOnWriteArrayList}, so an
 * observer can be added or removed while notifications are being sent.</p>
 *
 * <p>Booking is {@code synchronized}: checking that a slot is free and saving the appointment happen as
 * one step, so two threads can never book the same doctor at the same time.</p>
 */
public class AppointmentService {

    /** Earliest first, then by ID. */
    public static final Comparator<Appointment> BY_DATE_TIME =
            null /* TODO: initialise */;

    private DataStore<Appointment> appointments;
    private PatientService patientService;
    private DoctorService doctorService;
    private IdGenerator ids;
    private Clock clock;
    private final List<AppointmentObserver> observers = new CopyOnWriteArrayList<>();

    /**
     * Creates the service.
     *
     * @param appointments   where appointments are stored
     * @param patientService looks up patients
     * @param doctorService  looks up doctors
     * @param ids            hands out appointment IDs
     * @param clock          the clock used for "now" (tests pass a fixed one)
     */
    public AppointmentService(DataStore<Appointment> appointments, PatientService patientService,
                              DoctorService doctorService, IdGenerator ids, Clock clock) {
        // TODO: implement this constructor
    }

    /**
     * Registers an observer.
     *
     * @param observer the observer
     */
    public void addObserver(AppointmentObserver observer) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.addObserver");
    }

    /**
     * Unregisters an observer.
     *
     * @param observer the observer
     * @return true if it was registered
     */
    public boolean removeObserver(AppointmentObserver observer) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.removeObserver");
    }

    private void notifyObservers(AppointmentEvent event, Appointment appointment) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.notifyObservers");
    }

    /** {@return the current time from this service's clock} */
    public LocalDateTime now() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.now");
    }

    /**
     * Books a new PENDING appointment.
     *
     * <p>Rules: the patient and doctor exist, the doctor is available, the time is a valid future slot
     * (see {@link Validator#validateAppointmentTime}), and neither the doctor nor the patient already
     * has an appointment at that time.</p>
     *
     * @param patientId the patient ID
     * @param doctorId  the doctor ID
     * @param dateTime  the start time
     * @param type      the kind of visit
     * @param reason    the reason or symptoms
     * @return the stored appointment
     */
    public synchronized Appointment bookAppointment(int patientId, int doctorId, LocalDateTime dateTime,
                                                    AppointmentType type, String reason) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.bookAppointment");
    }

    private Optional<Appointment> findClash(Predicate<Appointment> sameParty, LocalDateTime dateTime) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.findClash");
    }

    /**
     * Returns true if the doctor has nothing booked at that time.
     *
     * @param doctorId the doctor ID
     * @param dateTime the start time
     * @return true if the slot is free
     */
    public boolean isSlotFree(int doctorId, LocalDateTime dateTime) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.isSlotFree");
    }

    /**
     * Suggests the doctor's next free slots (delegates to {@link AIHelper#suggestSlots}).
     *
     * @param doctorId the doctor ID
     * @param fromDate the first day to look at
     * @param count    how many slots
     * @return free start times, earliest first
     */
    public List<LocalDateTime> suggestSlots(int doctorId, LocalDate fromDate, int count) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.suggestSlots");
    }

    /**
     * Returns the appointment with this ID. The checked exception forces callers to handle a missing
     * appointment.
     *
     * @param id the appointment ID
     * @return the appointment
     * @throws AppointmentNotFoundException if no appointment has this ID
     */
    public Appointment getAppointment(int id) throws AppointmentNotFoundException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.getAppointment");
    }

    /**
     * PENDING to CONFIRMED.
     *
     * @param id the appointment ID
     * @return the appointment
     * @throws AppointmentNotFoundException if no appointment has this ID
     */
    public Appointment confirmAppointment(int id) throws AppointmentNotFoundException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.confirmAppointment");
    }

    /**
     * CONFIRMED to COMPLETED. A completed appointment can be billed.
     *
     * @param id the appointment ID
     * @return the appointment
     * @throws AppointmentNotFoundException if no appointment has this ID
     */
    public Appointment completeAppointment(int id) throws AppointmentNotFoundException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.completeAppointment");
    }

    /**
     * PENDING or CONFIRMED to CANCELLED. The slot becomes free again.
     *
     * @param id the appointment ID
     * @return the appointment
     * @throws AppointmentNotFoundException if no appointment has this ID
     */
    public Appointment cancelAppointment(int id) throws AppointmentNotFoundException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.cancelAppointment");
    }

    private Appointment changeStatus(int id, AppointmentStatus next, AppointmentEvent event)
            throws AppointmentNotFoundException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.changeStatus");
    }

    /** {@return all appointments, earliest first} */
    public List<Appointment> listAppointments() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.listAppointments");
    }

    /**
     * {@return that patient's appointments, earliest first}
     *
     * @param patientId the patient ID (must exist)
     */
    public List<Appointment> getAppointmentsForPatient(int patientId) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.getAppointmentsForPatient");
    }

    /**
     * {@return that doctor's appointments, earliest first}
     *
     * @param doctorId the doctor ID (must exist)
     */
    public List<Appointment> getAppointmentsForDoctor(int doctorId) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.getAppointmentsForDoctor");
    }

    /**
     * {@return appointments with that status, earliest first}
     *
     * @param status the status
     */
    public List<Appointment> getAppointmentsByStatus(AppointmentStatus status) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.getAppointmentsByStatus");
    }

    /** {@return PENDING and CONFIRMED appointments that start after now, earliest first} */
    public List<Appointment> getUpcomingAppointments() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.getUpcomingAppointments");
    }

    /**
     * Deletes every cancelled appointment (cancelled appointments are never billed, so no bill points to
     * them).
     *
     * @return how many were removed
     */
    public synchronized int removeCancelledAppointments() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.removeCancelledAppointments");
    }

    /** {@return the number of appointments} */
    public int count() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AppointmentService.count");
    }
}
