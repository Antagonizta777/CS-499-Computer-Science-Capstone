package edu.snhu.cs499.contact;

import java.util.List;

/**
 * Dependency-free checks for the CS 499 ContactDirectory artifact.
 * Run with the command documented in CS499/README.md.
 */
public final class ContactDirectoryChecks {
    private int checks;

    public static void main(String[] args) {
        ContactDirectoryChecks suite = new ContactDirectoryChecks();
        suite.runAll();
        System.out.println("All " + suite.checks + " contact-directory checks passed.");
    }

    private void runAll() {
        acceptsValidBoundaryValues();
        rejectsInvalidValues();
        addsFindsAndDeletesContacts();
        rejectsDuplicateIds();
        updatesWithoutChangingIdentity();
        preservesInsertionOrderAndProtectsSnapshot();
    }

    private void acceptsValidBoundaryValues() {
        // [ISTQB-1] Boundary-valid values confirm that the exact allowed limits
        // are accepted rather than being one character too restrictive.
        Contact contact = new Contact(
                "1234567890",
                "1234567890",
                "Last",
                "0123456789",
                "123456789012345678901234567890");

        equal("1234567890", contact.getContactId(), "maximum-length ID is accepted");
        equal("1234567890", contact.getFirstName(), "maximum-length name is accepted");
        equal("123456789012345678901234567890", contact.getAddress(),
                "maximum-length address is accepted");
    }

    private void rejectsInvalidValues() {
        // [ISTQB-1] Equivalence classes and negative boundary cases verify that
        // null, blank, malformed, overlong, and non-ASCII values fail predictably.
        expectIllegalArgument(() -> new Contact(null, "A", "B", "0123456789", "Street"),
                "null ID is rejected");
        expectIllegalArgument(() -> new Contact(" ", "A", "B", "0123456789", "Street"),
                "blank and invalid-format ID is rejected");
        expectIllegalArgument(() -> new Contact("id!", "A", "B", "0123456789", "Street"),
                "ID outside the allowlist is rejected");
        expectIllegalArgument(() -> new Contact("12345678901", "A", "B", "0123456789", "Street"),
                "overlong ID is rejected");
        expectIllegalArgument(() -> new Contact("id", " ", "B", "0123456789", "Street"),
                "blank name is rejected");
        expectIllegalArgument(() -> new Contact("id", "12345678901", "B", "0123456789", "Street"),
                "overlong name is rejected");
        expectIllegalArgument(() -> new Contact("id", "A", "B", "123456789", "Street"),
                "short phone is rejected");
        expectIllegalArgument(() -> new Contact("id", "A", "B", "012345678x", "Street"),
                "nondigit phone is rejected");
        expectIllegalArgument(() -> new Contact("id", "A", "B", "٠١٢٣٤٥٦٧٨٩", "Street"),
                "non-ASCII phone digits are rejected");
        expectIllegalArgument(() -> new Contact("id", "A", "B", "0123456789", " "),
                "blank address is rejected");
        expectIllegalArgument(() -> new Contact("id", "A", "B", "0123456789",
                "1234567890123456789012345678901"), "overlong address is rejected");
    }

    private void addsFindsAndDeletesContacts() {
        ContactDirectory directory = new ContactDirectory();
        Contact contact = contact("A1", "Ada");
        directory.add(contact);

        equal(contact, directory.findById("A1").orElseThrow(),
                "stored contact is found by ID");
        check(directory.findById("B2").isEmpty(), "missing contact is explicit");
        check(directory.deleteById("A1"), "existing contact is deleted");
        check(!directory.deleteById("A1"), "deleting a missing contact reports false");
        check(directory.findById("A1").isEmpty(), "deleted contact is no longer found");
        expectIllegalArgument(() -> directory.findById("bad!"), "malformed lookup ID is rejected");
    }

    private void rejectsDuplicateIds() {
        ContactDirectory directory = new ContactDirectory();
        directory.add(contact("A1", "Ada"));
        expectIllegalArgument(() -> directory.add(contact("A1", "Grace")),
                "duplicate contact ID is rejected");
        equal("Ada", directory.findById("A1").orElseThrow().getFirstName(),
                "duplicate rejection leaves the original contact unchanged");
        expectIllegalArgument(() -> directory.add(null), "null contact is rejected");
    }

    private void updatesWithoutChangingIdentity() {
        ContactDirectory directory = new ContactDirectory();
        directory.add(contact("A1", "Ada"));

        check(directory.updateFirstName("A1", "Grace"), "first name is updated");
        check(directory.updateLastName("A1", "Hopper"), "last name is updated");
        check(directory.updatePhone("A1", "1112223333"), "phone is updated");
        check(directory.updateAddress("A1", "New Street"), "address is updated");
        Contact updated = directory.findById("A1").orElseThrow();
        equal("A1", updated.getContactId(), "updates preserve the immutable ID");
        equal("Grace", updated.getFirstName(), "new first name is stored");
        equal("Hopper", updated.getLastName(), "new last name is stored");
        equal("1112223333", updated.getPhone(), "new phone is stored");
        equal("New Street", updated.getAddress(), "new address is stored");
        check(!directory.updateFirstName("missing", "Name"),
                "updating a missing contact reports false");

        expectIllegalArgument(() -> directory.updatePhone("A1", "invalid"),
                "invalid update is rejected");
        equal("1112223333", directory.findById("A1").orElseThrow().getPhone(),
                "failed update does not change stored state");
    }

    private void preservesInsertionOrderAndProtectsSnapshot() {
        ContactDirectory directory = new ContactDirectory();
        directory.add(contact("A1", "Ada"));
        directory.add(contact("B2", "Grace"));

        List<Contact> snapshot = directory.list();
        equal("A1", snapshot.get(0).getContactId(), "first inserted ID is listed first");
        equal("B2", snapshot.get(1).getContactId(), "second inserted ID is listed second");
        expectUnsupported(() -> snapshot.add(contact("C3", "Katherine")),
                "returned snapshot cannot be modified");
        equal(2, directory.list().size(), "snapshot mutation cannot affect directory");
    }

    private Contact contact(String id, String firstName) {
        return new Contact(id, firstName, "Lovelace", "0123456789", "Main Street");
    }

    private void check(boolean condition, String message) {
        checks++;
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private void equal(Object expected, Object actual, String message) {
        check(expected == null ? actual == null : expected.equals(actual),
                message + " (expected " + expected + ", got " + actual + ")");
    }

    private void expectIllegalArgument(Runnable action, String message) {
        checks++;
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError(message + " (no IllegalArgumentException was thrown)");
    }

    private void expectUnsupported(Runnable action, String message) {
        checks++;
        try {
            action.run();
        } catch (UnsupportedOperationException expected) {
            return;
        }
        throw new AssertionError(message + " (no UnsupportedOperationException was thrown)");
    }
}
