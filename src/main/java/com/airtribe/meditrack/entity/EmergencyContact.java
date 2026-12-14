package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.util.Validator;

import java.io.Serializable;

/**
 * Who to call in an emergency. It is a <b>mutable</b> object held inside a {@link Patient}, which is
 * exactly why {@link Patient#clone()} must copy it: a shallow copy would share it with the original.
 */
public class EmergencyContact implements Serializable, Cloneable {

    private static final long serialVersionUID = 1L;

    private String name;
    private String relation;
    private String phone;

    /**
     * Creates a contact.
     *
     * @param name     the contact's name
     * @param relation for example "Brother"; may be blank
     * @param phone    a 10-digit mobile number
     */
    public EmergencyContact(String name, String relation, String phone) {
        // TODO: implement this constructor
    }

    /** {@return the contact's name} */
    public String getName() {
        return name;
    }

    /**
     * Sets the {@code name} value, after validating it.
     *
     * @param name the new name
     */
    public void setName(String name) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: EmergencyContact.setName");
    }

    /** {@return the relation, or {@code null}} */
    public String getRelation() {
        return relation;
    }

    /**
     * Sets the {@code relation} value, after validating it.
     *
     * @param relation the new relation; blank removes it
     */
    public void setRelation(String relation) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: EmergencyContact.setRelation");
    }

    /** {@return the mobile number} */
    public String getPhone() {
        return phone;
    }

    /**
     * Sets the {@code phone} value, after validating it.
     *
     * @param phone the new mobile number
     */
    public void setPhone(String phone) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: EmergencyContact.setPhone");
    }

    /** {@return an independent copy (all fields are Strings, which are immutable)} */
    @Override
    public EmergencyContact clone() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: EmergencyContact.clone");
    }

    @Override
    public String toString() {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: EmergencyContact.toString");
    }
}
