package edu.snhu.contact;

import java.util.ArrayList;

public class ContactService {

    private ArrayList<Contact> contacts = new ArrayList<>();


    public void addContact(Contact contact) {

        // check that contact ID is unique
        for (Contact existingContact : contacts) {

            if (existingContact.getContactId().equals(contact.getContactId())) {
                throw new IllegalArgumentException("Contact ID already exists");
            }
        }

        contacts.add(contact);
    }


    public void deleteContact(String contactId) {

        // remove contact using contact ID
        contacts.removeIf(contact -> contact.getContactId().equals(contactId));
    }


    public Contact getContact(String contactId) {

        // find contact using contact ID
        for (Contact contact : contacts) {

            if (contact.getContactId().equals(contactId)) {
                return contact;
            }
        }

        return null;
    }


    public void updateFirstName(String contactId, String firstName) {

        Contact contact = getContact(contactId);

        if (contact != null) {
            contact.setFirstName(firstName);
        }
    }


    public void updateLastName(String contactId, String lastName) {

        Contact contact = getContact(contactId);

        if (contact != null) {
            contact.setLastName(lastName);
        }
    }


    public void updatePhone(String contactId, String phone) {

        Contact contact = getContact(contactId);

        if (contact != null) {
            contact.setPhone(phone);
        }
    }


    public void updateAddress(String contactId, String address) {

        Contact contact = getContact(contactId);

        if (contact != null) {
            contact.setAddress(address);
        }
    }
}
