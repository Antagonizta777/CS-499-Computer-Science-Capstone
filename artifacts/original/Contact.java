package edu.snhu.contact;

public class Contact {

    private String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;


    public Contact(String contactId, String firstName, String lastName, String phone, String address) {

        // check that contact ID is not null and is not longer than 10 characters
        if (contactId == null || contactId.length() > 10) {
            throw new IllegalArgumentException("Invalid contact ID");
        }

        // check that first name is not null and is not longer than 10 characters
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("Invalid first name");
        }

        // check that last name is not null and is not longer than 10 characters
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Invalid last name");
        }

        // check that phone is not null and is exactly 10 digits
        if (phone == null || phone.length() != 10) {
            throw new IllegalArgumentException("Invalid phone");
        }

        // check that address is not null and is not longer than 30 characters
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Invalid address");
        }


        this.contactId = contactId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.address = address;
    }


    // contact ID cannot be updated
    public String getContactId() {
        return contactId;
    }


    public String getFirstName() {
        return firstName;
    }


    public void setFirstName(String firstName) {

        // check first name before updating
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("Invalid first name");
        }

        this.firstName = firstName;
    }


    public String getLastName() {
        return lastName;
    }


    public void setLastName(String lastName) {

        // check last name before updating
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Invalid last name");
        }

        this.lastName = lastName;
    }


    public String getPhone() {
        return phone;
    }


    public void setPhone(String phone) {

        // check phone before updating
        if (phone == null || phone.length() != 10) {
            throw new IllegalArgumentException("Invalid phone");
        }

        this.phone = phone;
    }


    public String getAddress() {
        return address;
    }


    public void setAddress(String address) {

        // check address before updating
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Invalid address");
        }

        this.address = address;
    }
}
