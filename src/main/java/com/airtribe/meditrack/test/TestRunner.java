package com.airtribe.meditrack.test;

/**
 * Manual tests without a test library (the brief says no JUnit).
 *
 * <p>Write small helpers such as {@code check(String name, boolean condition)} and
 * {@code checkThrows(String name, Class<? extends Throwable> type, Runnable body)} that print PASS or FAIL,
 * count the results, print a summary, and end with {@code System.exit(failed == 0 ? 0 : 1)}.</p>
 *
 * <p>Suggested areas to cover:</p>
 * <ol>
 *   <li>Validator and DateUtil: every input rule, impossible dates, clinic hours</li>
 *   <li>Encapsulation and inheritance: a rejected setter leaves the object unchanged</li>
 *   <li>Polymorphism: every {@code searchPatient} overload, {@code generateBill()} on each bill type</li>
 *   <li>Deep vs shallow copy of {@code Patient} and {@code Appointment}</li>
 *   <li>Immutability of {@code BillSummary}</li>
 *   <li>Appointment booking rules and status changes</li>
 *   <li>Billing amounts for each bill type and plan</li>
 *   <li>Observer notifications and reminders</li>
 *   <li>CSV and serialization round trips, and bad CSV lines</li>
 *   <li>Concurrency: unique IDs from several threads</li>
 * </ol>
 *
 * <p>Tip: give the services a fixed {@link java.time.Clock}, so date rules give the same answer every day.</p>
 *
 * <p>Run: {@code java -cp out com.airtribe.meditrack.test.TestRunner}</p>
 */
public final class TestRunner {

    private TestRunner() {
    }

    /**
     * Runs every test group.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        // TODO: write the tests
        throw new UnsupportedOperationException("TODO: TestRunner.main");
    }
}
