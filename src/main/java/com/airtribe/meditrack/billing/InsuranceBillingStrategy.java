package com.airtribe.meditrack.billing;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.Patient;

/** The insurer covers 70% of the subtotal, at most Rs. 1500 per bill. Only for insured patients. */
public class InsuranceBillingStrategy implements BillingStrategy {

    private static final long serialVersionUID = 1L;

    /** Creates the plan. It has no state, so one instance can be shared. */
    public InsuranceBillingStrategy() {
    }

    @Override
    public String getCode() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: InsuranceBillingStrategy.getCode");
    }

    @Override
    public String getName() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: InsuranceBillingStrategy.getName");
    }

    @Override
    public double calculateDiscount(double subtotal, Patient patient) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: InsuranceBillingStrategy.calculateDiscount");
    }

    @Override
    public boolean isApplicableTo(Patient patient) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: InsuranceBillingStrategy.isApplicableTo");
    }

    @Override
    public String getEligibility() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: InsuranceBillingStrategy.getEligibility");
    }
}
