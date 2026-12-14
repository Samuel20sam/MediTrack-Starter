package com.airtribe.meditrack.billing;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.Patient;

/** 20% off the subtotal for patients aged 60 or more. */
public class SeniorCitizenBillingStrategy implements BillingStrategy {

    private static final long serialVersionUID = 1L;

    /** Creates the plan. It has no state, so one instance can be shared. */
    public SeniorCitizenBillingStrategy() {
    }

    @Override
    public String getCode() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: SeniorCitizenBillingStrategy.getCode");
    }

    @Override
    public String getName() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: SeniorCitizenBillingStrategy.getName");
    }

    @Override
    public double calculateDiscount(double subtotal, Patient patient) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: SeniorCitizenBillingStrategy.calculateDiscount");
    }

    @Override
    public boolean isApplicableTo(Patient patient) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: SeniorCitizenBillingStrategy.isApplicableTo");
    }

    @Override
    public String getEligibility() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: SeniorCitizenBillingStrategy.getEligibility");
    }
}
