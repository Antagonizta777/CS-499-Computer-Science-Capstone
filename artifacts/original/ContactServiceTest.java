package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.snhu.contact.Contact;
import edu.snhu.contact.ContactService;


class ContactServiceTest {


    @Test
    void testAddContact() {

        // create service and contact
        ContactService service = new ContactService();

        Contact contact = new Contact(
                "123",
                "John",
                "Smith",
                "1234567890",
                "Address"
        );


        // add contact
        service.addContact(contact);


        // verify contact was added
        assertEquals(
                "John",
                service.getContact("123").getFirstName()
        );
    }


    @Test
    void testDuplicateContactId() {

        ContactService service = new ContactService();


        Contact contact1 = new Contact(
                "123",
                "John",
                "Smith",
                "1234567890",
                "Address"
        );


        Contact contact2 = new Contact(
                "123",
                "Mike",
                "Jones",
                "0987654321",
                "Address"
        );


        service.addContact(contact1);


        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(contact2);
        });
    }


    @Test
    void testDeleteContact() {

        ContactService service = new ContactService();


        Contact contact = new Contact(
                "123",
                "John",
                "Smith",
                "1234567890",
                "Address"
        );


        service.addContact(contact);


        service.deleteContact("123");


        assertNull(service.getContact("123"));
    }


    @Test
    void testDeleteMissingContact() {

        ContactService service = new ContactService();


        service.deleteContact("999");
    }


    @Test
    void testUpdateContact() {

        ContactService service = new ContactService();


        Contact contact = new Contact(
                "123",
                "John",
                "Smith",
                "1234567890",
                "Address"
        );


        service.addContact(contact);


        service.updateFirstName("123", "Mike");
        service.updateLastName("123", "Jones");
        service.updatePhone("123", "0987654321");
        service.updateAddress("123", "New Address");


        assertEquals(
                "Mike",
                service.getContact("123").getFirstName()
        );

        assertEquals(
                "Jones",
                service.getContact("123").getLastName()
        );

        assertEquals(
                "0987654321",
                service.getContact("123").getPhone()
        );

        assertEquals(
                "New Address",
                service.getContact("123").getAddress()
        );
    }


    @Test
    void testMissingContact() {

        ContactService service = new ContactService();


        assertNull(service.getContact("999"));
    }
}