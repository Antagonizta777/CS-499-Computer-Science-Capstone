package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.snhu.contact.Contact;


class ContactTest {


    @Test
    void testContactCreation() {

        // create contact with valid information
        Contact contact = new Contact(
                "123",
                "John",
                "Smith",
                "1234567890",
                "123 Main Street"
        );


        // check that contact information was saved correctly
        assertEquals("123", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }


    @Test
    void testContactIdTooLong() {

        // contact ID cannot be longer than 10 characters
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345678901",
                    "John",
                    "Smith",
                    "1234567890",
                    "Address"
            );
        });
    }


    @Test
    void testNullContactId() {

        // contact ID cannot be null
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    null,
                    "John",
                    "Smith",
                    "1234567890",
                    "Address"
            );
        });
    }


    @Test
    void testFirstNameTooLong() {

        // first name cannot be longer than 10 characters
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "123",
                    "Christopher",
                    "Smith",
                    "1234567890",
                    "Address"
            );
        });
    }


    @Test
    void testNullFirstName() {

        // first name cannot be null
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "123",
                    null,
                    "Smith",
                    "1234567890",
                    "Address"
            );
        });
    }


    @Test
    void testLastNameTooLong() {

        // last name cannot be longer than 10 characters
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "123",
                    "John",
                    "SmithSmithSmith",
                    "1234567890",
                    "Address"
            );
        });
    }


    @Test
    void testNullLastName() {

        // last name cannot be null
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "123",
                    "John",
                    null,
                    "1234567890",
                    "Address"
            );
        });
    }


    @Test
    void testPhoneWrongLength() {

        // phone number must be exactly 10 digits
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "123",
                    "John",
                    "Smith",
                    "12345",
                    "Address"
            );
        });
    }


    @Test
    void testNullPhone() {

        // phone cannot be null
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "123",
                    "John",
                    "Smith",
                    null,
                    "Address"
            );
        });
    }


    @Test
    void testAddressTooLong() {

        // address cannot be longer than 30 characters
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "123",
                    "John",
                    "Smith",
                    "1234567890",
                    "This address is longer than thirty characters"
            );
        });
    }


    @Test
    void testNullAddress() {

        // address cannot be null
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "123",
                    "John",
                    "Smith",
                    "1234567890",
                    null
            );
        });
    }


    @Test
    void testUpdateContactFields() {

        // create contact
        Contact contact = new Contact(
                "123",
                "John",
                "Smith",
                "1234567890",
                "Address"
        );


        // update values
        contact.setFirstName("Mike");
        contact.setLastName("Jones");
        contact.setPhone("0987654321");
        contact.setAddress("New Address");


        // verify updates
        assertEquals("Mike", contact.getFirstName());
        assertEquals("Jones", contact.getLastName());
        assertEquals("0987654321", contact.getPhone());
        assertEquals("New Address", contact.getAddress());
    }


    @Test
    void testInvalidUpdates() {

        // create contact
        Contact contact = new Contact(
                "123",
                "John",
                "Smith",
                "1234567890",
                "Address"
        );


        // invalid first name
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName("Christopher");
        });


        // invalid last name
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setLastName("SmithSmithSmith");
        });


        // invalid phone
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone("123");
        });


        // invalid address
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setAddress(
                    "This address is longer than thirty characters"
            );
        });
    }
}