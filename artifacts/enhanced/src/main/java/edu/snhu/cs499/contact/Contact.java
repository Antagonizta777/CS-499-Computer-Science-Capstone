package edu.snhu.cs499.contact;

import java.util.regex.Pattern;

/**
 * Immutable contact record with the validation rules used by the CS 499
 * contact-directory enhancement.
 */
public final class Contact {
    private static final Pattern CONTACT_ID = Pattern.compile("[A-Za-z0-9_-]{1,10}");
    private static final Pattern PHONE = Pattern.compile("[0-9]{10}");

    private final String contactId;
    private final String firstName;
    private final String lastName;
    private final String phone;
    private final String address;

    public Contact(String contactId, String firstName, String lastName,
                   String phone, String address) {
        // [OWASP-1] Validate at object creation so malformed values never enter the model.
        this.contactId = validateContactId(contactId);
        this.firstName = validateName(firstName, "first name");
        this.lastName = validateName(lastName, "last name");
        this.phone = validatePhone(phone);
        this.address = validateAddress(address);
    }

    public String getContactId() {
        return contactId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    Contact withFirstName(String value) {
        return new Contact(contactId, value, lastName, phone, address);
    }

    Contact withLastName(String value) {
        return new Contact(contactId, firstName, value, phone, address);
    }

    Contact withPhone(String value) {
        return new Contact(contactId, firstName, lastName, value, address);
    }

    Contact withAddress(String value) {
        return new Contact(contactId, firstName, lastName, phone, value);
    }

    static String validateContactId(String value) {
        if (value == null || !CONTACT_ID.matcher(value).matches()) {
            throw new IllegalArgumentException(
                    "Contact ID must contain 1-10 ASCII letters, digits, underscores, or hyphens");
        }
        return value;
    }

    static String validateName(String value, String fieldName) {
        if (value == null || value.isBlank() || value.length() > 10) {
            throw new IllegalArgumentException(
                    fieldName + " must be nonblank and no longer than 10 characters");
        }
        return value;
    }

    static String validatePhone(String value) {
        if (value == null || !PHONE.matcher(value).matches()) {
            throw new IllegalArgumentException("Phone must contain exactly 10 ASCII digits");
        }
        return value;
    }

    static String validateAddress(String value) {
        if (value == null || value.isBlank() || value.length() > 30) {
            throw new IllegalArgumentException(
                    "Address must be nonblank and no longer than 30 characters");
        }
        return value;
    }
}
