package com.airtribe.meditrack.notification;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.util.DateUtil;

import java.time.Clock;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

/**
 * Creates console reminders for confirmed appointments that start within the next 24 hours.
 *
 * <p><b>Concurrency:</b> {@link #start(long)} schedules a {@link TimerTask} on a background
 * {@link Timer} thread that calls {@link #checkUpcoming()} at a fixed rate. That thread only
 * <i>queues</i> reminder messages; the console thread prints them with {@link #drainReminders()} before
 * it shows a menu, so a reminder never appears in the middle of what the user is typing. The shared
 * state is built for two threads: a {@link ConcurrentLinkedQueue}, a concurrent set and an
 * {@link AtomicInteger}.</p>
 *
 * <p>It is also an {@link AppointmentObserver}: a confirmation triggers a check at once, and a
 * cancellation removes any queued reminder for that appointment.</p>
 */
public class ReminderService implements AppointmentObserver {

    /**
     * A queued reminder.
     *
     * @param appointmentId the appointment it is about
     * @param message       the text to print
     */
    public record Reminder(int appointmentId, String message) {
    }

    private Supplier<List<Appointment>> appointments;
    private Clock clock;
    private Duration window;
    private final Queue<Reminder> pending = new ConcurrentLinkedQueue<>();
    private final Set<Integer> remindedIds = null /* TODO: initialise */;
    private final AtomicInteger remindersCreated = new AtomicInteger();
    private final AtomicInteger checksRun = new AtomicInteger();
    private Timer timer;

    /**
     * Creates the service. Nothing runs in the background until {@link #start(long)} is called.
     *
     * @param appointments supplies the current appointments, for example {@code store::findAll}
     * @param clock        the clock (tests pass a fixed one)
     * @param window       how far ahead to look
     */
    public ReminderService(Supplier<List<Appointment>> appointments, Clock clock, Duration window) {
        // TODO: implement this constructor
    }

    /**
     * Starts the background thread. It is a daemon thread, so it never keeps the program running.
     * Calling it again while running does nothing.
     *
     * @param periodMillis time between two checks; the first check runs after one period
     */
    public synchronized void start(long periodMillis) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ReminderService.start");
    }

    /** Stops the background thread. Safe to call more than once. */
    public synchronized void stop() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ReminderService.stop");
    }

    /** {@return true while the background thread is scheduled} */
    public synchronized boolean isRunning() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ReminderService.isRunning");
    }

    /**
     * Queues one reminder for every confirmed appointment that starts within the window and has not
     * been reminded yet. Safe to call from any thread.
     *
     * @return how many reminders were queued by this call
     */
    public int checkUpcoming() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ReminderService.checkUpcoming");
    }

    private static String format(Appointment appointment, LocalDateTime now) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ReminderService.format");
    }

    /**
     * Removes and returns every queued reminder message, oldest first.
     *
     * @return the messages; empty if there are none
     */
    public List<String> drainReminders() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ReminderService.drainReminders");
    }

    /** {@return how many reminders were created since start-up} */
    public int getRemindersCreated() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ReminderService.getRemindersCreated");
    }

    /** {@return how many times {@link #checkUpcoming()} has run, by either thread} */
    public int getChecksRun() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ReminderService.getChecksRun");
    }

    @Override
    public void onAppointmentEvent(AppointmentEvent event, Appointment appointment) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ReminderService.onAppointmentEvent");
    }
}
