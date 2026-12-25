package edu.snhu.cs499.contact;

import java.util.regex.Pattern;

/**
 * Immutable contact record with the validation rules used by the CS 499
 * contact-directory enhancement.
 */
public final class Contact {
    // [OWASP-1] Allowlisting a compact ID and phone format prevents control
    // characters and malformed data from becoming trusted application values.
    private static final Pattern CONTACT_ID = Pattern.compile("[A-Za-z0-9_-]{1,10}");
    private static final Pattern PHONE = Pattern.compile("[0-9]{10}");

    // [Java-3] final fields support immutability: all values are validated once,
    // and an update creates a replacement object instead of exposing field mutation.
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
        // [OWASP-1] Reusing the constructor applies the same validation rule
        // to updates that was used when the contact was originally created.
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
        // [OWASP-1] Rejecting null and anything outside the allowlist at the
        // boundary keeps IDs safe for keys, logs, and later database operations.
        if (value == null || !CONTACT_ID.matcher(value).matches()) {
            throw new IllegalArgumentException(
                    "Contact ID must contain 1-10 ASCII letters, digits, underscores, or hyphens");
        }
        return value;
    }

    static String validateName(String value, String fieldName) {
        // [OWASP-1] Names are required and length-bounded to prevent blank
        // identities and oversized values from entering the directory.
        if (value == null || value.isBlank() || value.length() > 10) {
            throw new IllegalArgumentException(
                    fieldName + " must be nonblank and no longer than 10 characters");
        }
        return value;
    }

    static String validatePhone(String value) {
        // [OWASP-1] The ASCII-digit allowlist rejects punctuation and Unicode
        // digit lookalikes that could create inconsistent phone representations.
        if (value == null || !PHONE.matcher(value).matches()) {
            throw new IllegalArgumentException("Phone must contain exactly 10 ASCII digits");
        }
        return value;
    }

    static String validateAddress(String value) {
        // [OWASP-1] A nonblank, 30-character maximum is an explicit boundary
        // for preserving existing CS-320 requirements and database constraints.
        if (value == null || value.isBlank() || value.length() > 30) {
            throw new IllegalArgumentException(
                    "Address must be nonblank and no longer than 30 characters");
        }
        return value;
    }
}
