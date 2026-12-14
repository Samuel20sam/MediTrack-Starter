package com.airtribe.meditrack.billing;

import com.airtribe.meditrack.entity.Patient;

/** No discount: the patient pays the subtotal plus tax. */
public class StandardBillingStrategy implements BillingStrategy {

    private static final long serialVersionUID = 1L;

    /** Creates the plan. It has no state, so one instance can be shared. */
    public StandardBillingStrategy() {
    }

    @Override
    public String getCode() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: StandardBillingStrategy.getCode");
    }

    @Override
    public String getName() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: StandardBillingStrategy.getName");
    }

    @Override
    public double calculateDiscount(double subtotal, Patient patient) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: StandardBillingStrategy.calculateDiscount");
    }
}
