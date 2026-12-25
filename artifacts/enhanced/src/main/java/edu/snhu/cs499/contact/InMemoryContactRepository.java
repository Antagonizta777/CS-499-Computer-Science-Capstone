package edu.snhu.cs499.contact;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class InMemoryContactRepository implements ContactRepository {
    // [Java-1] LinkedHashMap provides expected constant-time ID operations and
    // retains insertion order for stable, predictable listing.
    private final Map<String, Contact> contacts = new LinkedHashMap<>();

    @Override
    public synchronized void add(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact must not be null");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists");
        }
        contacts.put(contact.getContactId(), contact);
    }

    @Override
    public synchronized Optional<Contact> findById(String contactId) {
        Contact.validateContactId(contactId);
        return Optional.ofNullable(contacts.get(contactId));
    }

    @Override
    public synchronized boolean deleteById(String contactId) {
        Contact.validateContactId(contactId);
        return contacts.remove(contactId) != null;
    }

    @Override
    public synchronized List<Contact> list() {
        // [Java-3] List.copyOf returns an unmodifiable snapshot; callers receive
        // data but cannot alter the repository's private backing map.
        return List.copyOf(contacts.values());
    }

    @Override
    public synchronized boolean update(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact must not be null");
        }
        if (!contacts.containsKey(contact.getContactId())) {
            return false;
        }
        contacts.put(contact.getContactId(), contact);
        return true;
    }
}
