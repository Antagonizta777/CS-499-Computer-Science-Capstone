package edu.snhu.cs499.contact;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * In-memory contact directory keyed by immutable contact ID.
 */
public final class ContactDirectory {
    // [Java-1] Expected constant-time basic operations suit ID lookups; LinkedHashMap
    // also preserves insertion order for predictable listing.
    private final Map<String, Contact> contacts = new LinkedHashMap<>();

    public synchronized void add(Contact contact) {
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
        Contact.validateContactId(contactId);
        return Optional.ofNullable(contacts.get(contactId));
    }

    public synchronized boolean deleteById(String contactId) {
        Contact.validateContactId(contactId);
        return contacts.remove(contactId) != null;
    }

    public synchronized boolean updateFirstName(String contactId, String firstName) {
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
