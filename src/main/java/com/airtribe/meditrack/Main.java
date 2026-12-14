package com.airtribe.meditrack;

import com.airtribe.meditrack.billing.BillFactory;
import com.airtribe.meditrack.billing.BillingStrategy;
import com.airtribe.meditrack.config.AppConfig;
import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.AppointmentType;
import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.EmergencyContact;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.notification.ConsoleNotificationObserver;
import com.airtribe.meditrack.service.AnalyticsService;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.service.BillingService;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;
import com.airtribe.meditrack.service.PersistenceService;
import com.airtribe.meditrack.util.AIHelper;
import com.airtribe.meditrack.util.ConsoleInput;
import com.airtribe.meditrack.util.DateUtil;
import com.airtribe.meditrack.util.Validator;

import java.io.IOException;
import java.io.PrintStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;

/**
 * Entry point: a menu-driven console for MediTrack.
 *
 * <p>{@code Main} only reads input, calls the services and prints results. Every business rule lives in
 * the services and entities, so the same rules apply to the menu, the CSV loader and the tests.</p>
 *
 * <p>Command-line options:</p>
 * <ul>
 *   <li>{@code --loadData}: load the CSV files from the data folder at start-up;</li>
 *   <li>{@code --echo-input}: print every answer after its question (for piped input);</li>
 *   <li>{@code --help}: print the usage.</li>
 * </ul>
 */
public final class Main {

    /**
     * One numbered menu entry.
     *
     * @param label  the text shown
     * @param action what it does
     */
    private record MenuItem(String label, Action action) {
    }

    /** A menu action. It may throw checked exceptions; {@link #perform(Action)} reports them. */
    @FunctionalInterface
    private interface Action {
        void run() throws Exception;
    }

    private static final int SUGGESTED_SLOTS = 5;

    private ClinicContext clinic;
    private ConsoleInput in;
    private PrintStream out;
    private final AppConfig config = null /* TODO: initialise */;

    private PatientService patients;
    private DoctorService doctors;
    private AppointmentService appointments;
    private BillingService billing;
    private AnalyticsService analytics;
    private PersistenceService persistence;

    /**
     * Creates the console application.
     *
     * @param clinic the services
     * @param in     where answers come from
     * @param out    where output goes
     */
    Main(ClinicContext clinic, ConsoleInput in, PrintStream out) {
        // TODO: implement this constructor
    }

    /**
     * Starts MediTrack.
     *
     * @param args command-line options; see the class description
     */
    public static void main(String[] args) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.main");
    }

    private static void printUsage(PrintStream stream) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.printUsage");
    }

    /**
     * Runs the program until the user exits or the input ends.
     *
     * @param loadData true to load the CSV files first
     */
    void run(boolean loadData) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.run");
    }

    private void printBanner() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.printBanner");
    }

    // ================================================================== Menu helpers

    private void mainMenu() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.mainMenu");
    }

    private void runMenu(String title, List<MenuItem> items) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.runMenu");
    }

    private int showMenu(String title, List<MenuItem> items, String zeroLabel) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.showMenu");
    }

    /** Runs an action and reports any error, so one failed action never ends the program. */
    private void perform(Action action) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.perform");
    }

    private void printReminders() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.printReminders");
    }

    private boolean confirmExit() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.confirmExit");
    }

    private <T> void printList(String header, List<T> items, String emptyMessage) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.printList");
    }

    // ================================================================== Patients

    private void patientMenu() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.patientMenu");
    }

    private void registerPatient() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.registerPatient");
    }

    private EmergencyContact readEmergencyContact() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.readEmergencyContact");
    }

    private static List<String> parseAllergies(String text) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.parseAllergies");
    }

    private void listPatients() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.listPatients");
    }

    private void searchPatientById() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.searchPatientById");
    }

    private void printPatientDetails(Patient patient) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.printPatientDetails");
    }

    private void searchPatientByName() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.searchPatientByName");
    }

    private void searchPatientByAge() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.searchPatientByAge");
    }

    private void updatePatient() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.updatePatient");
    }

    private void deletePatient() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.deletePatient");
    }

    // ================================================================== Doctors

    private void doctorMenu() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.doctorMenu");
    }

    private void addDoctor() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.addDoctor");
    }

    private void listDoctors() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.listDoctors");
    }

    private void listDoctorsByFee() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.listDoctorsByFee");
    }

    private void filterDoctors() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.filterDoctors");
    }

    private void searchDoctors() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.searchDoctors");
    }

    private void updateDoctor() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.updateDoctor");
    }

    private void deleteDoctor() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.deleteDoctor");
    }

    // ================================================================== Appointments

    private void appointmentMenu() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.appointmentMenu");
    }

    /**
     * Books an appointment. Any argument that is not {@code null} is used instead of asking, so the
     * smart assistant can hand over the doctor and the symptoms.
     */
    private void bookAppointment(Integer presetPatientId, Integer presetDoctorId, String presetReason) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.bookAppointment");
    }

    private static Doctor requireAvailable(Doctor doctor) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.requireAvailable");
    }

    private LocalDateTime pickSlot(String text, List<LocalDateTime> slots, Doctor doctor) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.pickSlot");
    }

    private void listAppointments() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.listAppointments");
    }

    private void listUpcoming() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.listUpcoming");
    }

    private void appointmentsOfPatient() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.appointmentsOfPatient");
    }

    private void appointmentsOfDoctor() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.appointmentsOfDoctor");
    }

    private void viewAppointment() throws AppointmentNotFoundException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.viewAppointment");
    }

    private void changeStatus(String verb, AppointmentStatus target) throws AppointmentNotFoundException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.changeStatus");
    }

    private void removeCancelled() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.removeCancelled");
    }

    // ================================================================== Billing

    private void billingMenu() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.billingMenu");
    }

    private void generateBill() throws AppointmentNotFoundException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.generateBill");
    }

    private void viewBill() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.viewBill");
    }

    private void listBills() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.listBills");
    }

    private void markPaid() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.markPaid");
    }

    // ================================================================== Smart assistant

    private void assistantMenu() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.assistantMenu");
    }

    private void recommendDoctor() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.recommendDoctor");
    }

    private void showFreeSlots() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.showFreeSlots");
    }

    private void showKeywords() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.showKeywords");
    }

    // ================================================================== Reports

    private void reportMenu() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.reportMenu");
    }

    private void overview() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.overview");
    }

    private void specializationReport() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.specializationReport");
    }

    private void appointmentsPerDoctor() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.appointmentsPerDoctor");
    }

    // ================================================================== Data

    private void dataMenu() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.dataMenu");
    }

    private void saveCsv() throws IOException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.saveCsv");
    }

    private void loadCsv() throws IOException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.loadCsv");
    }

    private void saveSnapshot() throws IOException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.saveSnapshot");
    }

    private void loadSnapshot() throws IOException {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.loadSnapshot");
    }

    private boolean confirmReplace() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.confirmReplace");
    }

    private static String orDash(String value) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: Main.orDash");
    }
}
