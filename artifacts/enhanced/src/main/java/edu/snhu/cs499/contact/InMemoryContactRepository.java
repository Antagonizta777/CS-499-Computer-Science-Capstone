package edu.snhu.cs499.contact;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class InMemoryContactRepository implements ContactRepository {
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
