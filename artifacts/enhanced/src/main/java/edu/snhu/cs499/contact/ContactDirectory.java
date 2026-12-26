package edu.snhu.cs499.contact;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * In-memory contact directory mapping immutable contact IDs directly to contacts.
 */
public final class ContactDirectory {
    // [Java-1] The ID is the key, so lookups avoid scanning every contact.
    // LinkedHashMap also preserves insertion order for predictable listing.
    private final Map<String, Contact> contacts = new LinkedHashMap<>();

    public synchronized void add(Contact contact) {
        // [OWASP-1] The null and duplicate checks happen before storage so an
        // invalid or conflicting contact cannot replace an existing directory entry.
        if (contact == null) {
            throw new IllegalArgumentException("Contact must not be null");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists");
        }
        contacts.put(contact.getContactId(), contact);
    }

    // [Java-2] Optional makes the valid-but-missing lookup result explicit to callers.
    public synchronized Optional<Contact> findById(String contactId) {
        // [Java-2] Optional distinguishes a valid ID with no match from an
        // invalid ID or an unexpected null, making caller behavior explicit.
        Contact.validateContactId(contactId);
        // The contact ID is the map key; get returns its contact without a list scan.
        return Optional.ofNullable(contacts.get(contactId));
    }

    public synchronized boolean deleteById(String contactId) {
        Contact.validateContactId(contactId);
        return contacts.remove(contactId) != null;
    }

    public synchronized boolean updateFirstName(String contactId, String firstName) {
        // [OWASP-1] Validate both the key and replacement before mutating the
        // map; a failed validation leaves the prior contact unchanged.
        Contact.validateContactId(contactId);
        Contact.validateName(firstName, "first name");
        Contact current = contacts.get(contactId);
        if (current == null) {
            return false;
        }
        contacts.put(contactId, current.withFirstName(firstName));
        return true;
    }

    public synchronized boolean updateLastName(String contactId, String lastName) {
        Contact.validateContactId(contactId);
        Contact.validateName(lastName, "last name");
        Contact current = contacts.get(contactId);
        if (current == null) {
            return false;
        }
        contacts.put(contactId, current.withLastName(lastName));
        return true;
    }

    public synchronized boolean updatePhone(String contactId, String phone) {
        Contact.validateContactId(contactId);
        Contact.validatePhone(phone);
        Contact current = contacts.get(contactId);
        if (current == null) {
            return false;
        }
        contacts.put(contactId, current.withPhone(phone));
        return true;
    }

    public synchronized boolean updateAddress(String contactId, String address) {
        // [OWASP-1] This same boundary-validation pattern is used for every
        // field so creation and update behavior remain consistent.
        Contact.validateContactId(contactId);
        Contact.validateAddress(address);
        Contact current = contacts.get(contactId);
        if (current == null) {
            return false;
        }
        contacts.put(contactId, current.withAddress(address));
        return true;
    }

    // [Java-3] Return a defensive, unmodifiable snapshot instead of exposing the backing map.
    public synchronized List<Contact> list() {
        return List.copyOf(contacts.values());
    }
}
