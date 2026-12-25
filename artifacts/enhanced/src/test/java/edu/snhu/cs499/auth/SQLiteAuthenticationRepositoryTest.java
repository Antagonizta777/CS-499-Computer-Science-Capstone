package edu.snhu.cs499.auth;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;

class SQLiteAuthenticationRepositoryTest {
    @Test
    void registersAndAuthenticatesAUserAcrossRepositoryInstances() throws Exception {
        Path database = Files.createTempFile("cs499-auth-", ".sqlite");
        Files.delete(database);

        try (SQLiteAuthenticationRepository first =
                     new SQLiteAuthenticationRepository(database)) {
            first.register("AdaLovelace", "StrongPassword1!".toCharArray());
        }

        try (SQLiteAuthenticationRepository reopened =
                     new SQLiteAuthenticationRepository(database)) {
            assertEquals("adalovelace",
                    reopened.authenticate(" AdaLovelace ",
                            "StrongPassword1!".toCharArray()).orElseThrow());
        } finally {
            Files.deleteIfExists(database);
        }
    }

    @Test
    void rejectsWrongPasswordsAndUnknownUsers() throws Exception {
        Path database = Files.createTempFile("cs499-auth-", ".sqlite");
        Files.delete(database);

        try (SQLiteAuthenticationRepository repository =
                     new SQLiteAuthenticationRepository(database)) {
            repository.register("AdaLovelace", "StrongPassword1!".toCharArray());
            assertTrue(repository.authenticate("AdaLovelace",
                    "WrongPassword1!".toCharArray()).isEmpty());
            assertTrue(repository.authenticate("Nobody",
                    "StrongPassword1!".toCharArray()).isEmpty());
        } finally {
            Files.deleteIfExists(database);
        }
    }

    @Test
    void rejectsDuplicateAndInvalidUserData() throws Exception {
        Path database = Files.createTempFile("cs499-auth-", ".sqlite");
        Files.delete(database);

        try (SQLiteAuthenticationRepository repository =
                     new SQLiteAuthenticationRepository(database)) {
            repository.register("AdaLovelace", "StrongPassword1!".toCharArray());
            assertThrows(IllegalArgumentException.class, () ->
                    repository.register("adalovelace",
                            "AnotherStrong1!".toCharArray()));
            assertThrows(IllegalArgumentException.class, () ->
                    repository.register("ada lovelace",
                            "StrongPassword1!".toCharArray()));
            assertThrows(IllegalArgumentException.class, () ->
                    repository.register("AdaLovelace", "short".toCharArray()));
        } finally {
            Files.deleteIfExists(database);
        }
    }

    @Test
    void storesDistinctSaltAndHashValues() throws Exception {
        Path database = Files.createTempFile("cs499-auth-", ".sqlite");
        Files.delete(database);

        try (SQLiteAuthenticationRepository repository =
                     new SQLiteAuthenticationRepository(database)) {
            repository.register("AdaLovelace", "StrongPassword1!".toCharArray());
            repository.register("GraceHopper", "StrongPassword1!".toCharArray());

            try (java.sql.Connection connection =
                         java.sql.DriverManager.getConnection("jdbc:sqlite:" + database.toAbsolutePath());
                 java.sql.PreparedStatement statement =
                         connection.prepareStatement(
                                 "SELECT password_salt, password_hash FROM users "
                                         + "ORDER BY username")) {
                java.sql.ResultSet result = statement.executeQuery();
                result.next();
                byte[] adaSalt = result.getBytes("password_salt");
                byte[] adaHash = result.getBytes("password_hash");
                result.next();
                byte[] graceSalt = result.getBytes("password_salt");
                assertTrue(!java.util.Arrays.equals(adaSalt, graceSalt));
                assertTrue(adaHash.length == 32);
            }
        } finally {
            Files.deleteIfExists(database);
        }
    }
}
