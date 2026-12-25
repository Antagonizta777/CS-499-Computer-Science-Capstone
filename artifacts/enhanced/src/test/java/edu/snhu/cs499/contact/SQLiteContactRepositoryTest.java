package edu.snhu.cs499.contact;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;

class SQLiteContactRepositoryTest {
    @Test
    void storesAndRetrievesAContactAcrossRepositoryInstances() throws Exception {
        // [ISTQB-1] A temporary database makes this persistence test repeatable
        // and proves behavior across repository instances instead of process state.
        Path database = Files.createTempFile("cs499-contact-", ".sqlite");
        Files.delete(database);

        try (SQLiteContactRepository first = new SQLiteContactRepository(database)) {
            first.add(new Contact("db1", "Ada", "Lovelace",
                    "0123456789", "123 Main Street"));
        }

        try (SQLiteContactRepository reopened = new SQLiteContactRepository(database)) {
            Contact stored = reopened.findById("db1").orElseThrow();
            assertEquals("Ada", stored.getFirstName());
            assertEquals("Lovelace", stored.getLastName());
        } finally {
            Files.deleteIfExists(database);
        }
    }

    @Test
    void rejectsDuplicateIdsAndPreservesExistingData() throws Exception {
        // [ISTQB-1] The negative duplicate case verifies that failure leaves
        // the existing record unchanged, not only that an exception occurs.
        Path database = Files.createTempFile("cs499-contact-", ".sqlite");
        Files.delete(database);

        try (SQLiteContactRepository repository = new SQLiteContactRepository(database)) {
            repository.add(new Contact("db1", "Ada", "Lovelace",
                    "0123456789", "123 Main Street"));

            assertThrows(IllegalArgumentException.class, () ->
                    repository.add(new Contact("db1", "Grace", "Hopper",
                            "1112223333", "456 Second Street")));

            assertEquals("Ada",
                    repository.findById("db1").orElseThrow().getFirstName());
        } finally {
            Files.deleteIfExists(database);
        }
    }

    @Test
    void updatesDeletesAndDoesNotMutateMissingRecords() throws Exception {
        // [ISTQB-1] Positive update/delete cases and missing-ID assertions
        // cover the main state transitions and their documented false/no-result outcomes.
        Path database = Files.createTempFile("cs499-contact-", ".sqlite");
        Files.delete(database);

        try (SQLiteContactRepository repository = new SQLiteContactRepository(database)) {
            repository.add(new Contact("db1", "Ada", "Lovelace",
                    "0123456789", "123 Main Street"));

            Contact updated = new Contact("db1", "Grace", "Hopper",
                    "1112223333", "456 Second Street");
            assertTrue(repository.update(updated));
            assertEquals("Grace",
                    repository.findById("db1").orElseThrow().getFirstName());
            assertFalse(repository.update(new Contact("missing", "Name", "Person",
                    "1234567890", "Nowhere")));
            assertTrue(repository.deleteById("db1"));
            assertTrue(repository.findById("db1").isEmpty());
        } finally {
            Files.deleteIfExists(database);
        }
    }
}
