package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.interfaces.Payable;

import java.util.Comparator;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Reports built with <b>streams and lambdas</b>: counts, averages, groupings and totals, each in a few
 * lines without hand-written loops.
 */
public class AnalyticsService {

    private DoctorService doctorService;
    private AppointmentService appointmentService;
    private BillingService billingService;

    /**
     * Creates the service.
     *
     * @param doctorService      source of doctors
     * @param appointmentService source of appointments
     * @param billingService     source of bills
     */
    public AnalyticsService(DoctorService doctorService, AppointmentService appointmentService,
                            BillingService billingService) {
        // TODO: implement this constructor
    }

    /** {@return the average consultation fee of all doctors, or empty if there are none} */
    public OptionalDouble averageConsultationFee() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AnalyticsService.averageConsultationFee");
    }

    /** {@return the number of doctors in each specialization that has any, in enum order} */
    public Map<Specialization, Long> doctorCountBySpecialization() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AnalyticsService.doctorCountBySpecialization");
    }

    /** {@return the average fee in each specialization that has doctors, in enum order} */
    public Map<Specialization, Double> averageFeeBySpecialization() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AnalyticsService.averageFeeBySpecialization");
    }

    /**
     * Counts the non-cancelled appointments of every doctor, including doctors with none.
     *
     * @return doctor to count, busiest first, then by name
     */
    public Map<Doctor, Long> appointmentsPerDoctor() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AnalyticsService.appointmentsPerDoctor");
    }

    /** {@return the doctor with the most non-cancelled appointments, if any doctor has one} */
    public Optional<Doctor> busiestDoctor() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AnalyticsService.busiestDoctor");
    }

    /** {@return the number of appointments in every status, zeros included} */
    public Map<AppointmentStatus, Long> appointmentsByStatus() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AnalyticsService.appointmentsByStatus");
    }

    /** {@return the total of all paid bills} */
    public double totalRevenue() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AnalyticsService.totalRevenue");
    }

    /** {@return the total of all unpaid bills} */
    public double outstandingAmount() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AnalyticsService.outstandingAmount");
    }

    private static double sumOfBills(List<Bill> bills) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: AnalyticsService.sumOfBills");
    }
}
