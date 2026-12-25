package edu.snhu.cs499.auth;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Locale;
import java.util.Optional;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Stores accounts and verifies passwords with salted PBKDF2.
 */
public final class SQLiteAuthenticationRepository implements AutoCloseable {
    private static final int ITERATIONS = 310_000;
    private static final int SALT_BYTES = 16;
    private static final int HASH_BYTES = 32;
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final byte[] DUMMY_SALT = new byte[SALT_BYTES];

    private final String url;

    public SQLiteAuthenticationRepository(Path databasePath) {
        if (databasePath == null) {
            throw new IllegalArgumentException("Database path must not be null");
        }
        try {
            Path parent = databasePath.toAbsolutePath().getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            this.url = "jdbc:sqlite:" + databasePath.toAbsolutePath();
            createSchema();
        } catch (Exception exception) {
            throw new IllegalStateException("Could not initialize authentication database", exception);
        }
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }

    private void createSchema() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS users ("
                + "username TEXT PRIMARY KEY,"
                + "password_salt BLOB NOT NULL,"
                + "password_hash BLOB NOT NULL,"
                + "iterations INTEGER NOT NULL,"
                + "CHECK(length(username) BETWEEN 3 AND 32)"
                + ")";
        try (Connection connection = connect();
             Statement statement = connection.createStatement()) {
            statement.execute(sql);
        }
    }

    public void register(String username, char[] password) {
        try {
            String normalized = normalizeUsername(username);
            validatePassword(password);

            byte[] salt = new byte[SALT_BYTES];
            RANDOM.nextBytes(salt);
            byte[] hash = deriveHash(password, salt, ITERATIONS);

            String sql = "INSERT INTO users "
                    + "(username, password_salt, password_hash, iterations) "
                    + "VALUES (?, ?, ?, ?)";
            try (Connection connection = connect();
                 PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, normalized);
                statement.setBytes(2, salt);
                statement.setBytes(3, hash);
                statement.setInt(4, ITERATIONS);
                statement.executeUpdate();
            } catch (SQLException exception) {
                if ("23000".equals(exception.getSQLState())
                        || exception.getErrorCode() == 19) {
                    throw new IllegalArgumentException(
                            "Username already exists", exception);
                }
                throw new IllegalStateException(
                        "Could not register user", exception);
            }
        } finally {
            if (password != null) {
                java.util.Arrays.fill(password, '\0');
            }
        }
    }

    public Optional<String> authenticate(String username, char[] password) {
        try {
            String normalized = normalizeUsername(username);
            if (password == null || password.length < 12 || password.length > 128) {
                return Optional.empty();
            }

            String sql = "SELECT password_salt, password_hash, iterations "
                    + "FROM users WHERE username = ?";
            try (Connection connection = connect();
                 PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, normalized);
                try (ResultSet result = statement.executeQuery()) {
                    if (!result.next()) {
                        deriveHash(password, DUMMY_SALT, ITERATIONS);
                        return Optional.empty();
                    }

                    byte[] salt = result.getBytes("password_salt");
                    byte[] storedHash = result.getBytes("password_hash");
                    int iterations = result.getInt("iterations");
                    byte[] suppliedHash = deriveHash(password, salt, iterations);
                    return MessageDigest.isEqual(storedHash, suppliedHash)
                            ? Optional.of(normalized)
                            : Optional.empty();
                }
            } catch (SQLException exception) {
                throw new IllegalStateException("Could not authenticate user", exception);
            }
        } finally {
            if (password != null) {
                java.util.Arrays.fill(password, '\0');
            }
        }
    }

    private static String normalizeUsername(String username) {
        if (username == null) {
            throw new IllegalArgumentException("Username must not be null");
        }
        String normalized = username.trim().toLowerCase(Locale.ROOT);
        if (normalized.length() < 3 || normalized.length() > 32) {
            throw new IllegalArgumentException("Username must be 3-32 characters");
        }
        for (int i = 0; i < normalized.length(); i++) {
            char ch = normalized.charAt(i);
            if (!((ch >= 'a' && ch <= 'z')
                    || (ch >= '0' && ch <= '9')
                    || ch == '_' || ch == '.' || ch == '-')) {
                throw new IllegalArgumentException(
                        "Username may contain letters, digits, underscore, dot, or hyphen");
            }
        }
        return normalized;
    }

    private static void validatePassword(char[] password) {
        if (password == null || password.length < 12 || password.length > 128) {
            throw new IllegalArgumentException("Password must be 12-128 characters");
        }
    }

    private static byte[] deriveHash(char[] password, byte[] salt, int iterations) {
        try {
            PBEKeySpec spec = new PBEKeySpec(password, salt, iterations, HASH_BYTES * 8);
            try {
                SecretKeyFactory factory =
                        SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
                return factory.generateSecret(spec).getEncoded();
            } finally {
                spec.clearPassword();
            }
        } catch (NoSuchAlgorithmException | InvalidKeySpecException exception) {
            throw new IllegalStateException("Could not derive password hash", exception);
        }
    }

    @Override
    public void close() {
        // SQLite connections are opened and closed for each operation.
    }
}
