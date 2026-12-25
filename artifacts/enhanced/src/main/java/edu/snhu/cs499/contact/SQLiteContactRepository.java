package edu.snhu.cs499.contact;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * SQLite repository that separates persistence from contact validation and
 * directory behavior.
 */
public final class SQLiteContactRepository implements ContactRepository, AutoCloseable {
    private final String url;

    public SQLiteContactRepository(Path databasePath) {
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
            throw new IllegalStateException("Could not initialize SQLite database", exception);
        }
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }

    private void createSchema() throws SQLException {
        // [OWASP-1] Constraints provide defense in depth if another application
        // writes outside the validated Java API. [OWASP-2] Parameterized
        // statements keep caller text from being interpreted as SQL.
        String sql = "CREATE TABLE IF NOT EXISTS contacts ("
                + "contact_id TEXT PRIMARY KEY,"
                + "first_name TEXT NOT NULL,"
                + "last_name TEXT NOT NULL,"
                + "phone TEXT NOT NULL,"
                + "address TEXT NOT NULL,"
                + "CHECK(length(contact_id) BETWEEN 1 AND 10),"
                + "CHECK(length(first_name) BETWEEN 1 AND 10),"
                + "CHECK(length(last_name) BETWEEN 1 AND 10),"
                + "CHECK(length(phone) = 10),"
                + "CHECK(length(address) BETWEEN 1 AND 30)"
                + ")";
        try (Connection connection = connect();
             Statement statement = connection.createStatement()) {
            statement.execute(sql);
        }
    }

    @Override
    public void add(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact must not be null");
        }
        // [OWASP-2] Placeholder parameters separate contact values from SQL syntax,
        // preventing user values from changing the intent of the database command.
        String sql = "INSERT INTO contacts "
                + "(contact_id, first_name, last_name, phone, address) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            bind(statement, contact);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new IllegalArgumentException(
                    "Could not add contact; verify that the ID is unique", exception);
        }
    }

    @Override
    public Optional<Contact> findById(String contactId) {
        // [OWASP-1] Validate first so malformed keys are never sent to SQL.
        // [Java-2] Optional returns an explicit result for an ID that is valid but absent.
        Contact.validateContactId(contactId);
        String sql = "SELECT contact_id, first_name, last_name, phone, address "
                + "FROM contacts WHERE contact_id = ?";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, contactId);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? Optional.of(read(result)) : Optional.empty();
            }
        } catch (SQLException exception) {
            throw new IllegalStateException("Could not retrieve contact", exception);
        }
    }

    @Override
    public boolean deleteById(String contactId) {
        Contact.validateContactId(contactId);
        String sql = "DELETE FROM contacts WHERE contact_id = ?";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, contactId);
            return statement.executeUpdate() == 1;
        } catch (SQLException exception) {
            throw new IllegalStateException("Could not delete contact", exception);
        }
    }

    @Override
    public List<Contact> list() {
        String sql = "SELECT contact_id, first_name, last_name, phone, address "
                + "FROM contacts ORDER BY rowid";
        List<Contact> contacts = new ArrayList<>();
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                contacts.add(read(result));
            }
            return List.copyOf(contacts);
        } catch (SQLException exception) {
            throw new IllegalStateException("Could not list contacts", exception);
        }
    }

    @Override
    public boolean update(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact must not be null");
        }
        // [OWASP-2] Parameterized update values prevent SQL injection and the
        // contactId WHERE parameter targets only the intended primary-key row.
        String sql = "UPDATE contacts SET first_name = ?, last_name = ?, "
                + "phone = ?, address = ? WHERE contact_id = ?";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, contact.getFirstName());
            statement.setString(2, contact.getLastName());
            statement.setString(3, contact.getPhone());
            statement.setString(4, contact.getAddress());
            statement.setString(5, contact.getContactId());
            return statement.executeUpdate() == 1;
        } catch (SQLException exception) {
            throw new IllegalStateException("Could not update contact", exception);
        }
    }

    private void bind(PreparedStatement statement, Contact contact) throws SQLException {
        statement.setString(1, contact.getContactId());
        statement.setString(2, contact.getFirstName());
        statement.setString(3, contact.getLastName());
        statement.setString(4, contact.getPhone());
        statement.setString(5, contact.getAddress());
    }

    private Contact read(ResultSet result) throws SQLException {
        return new Contact(
                result.getString("contact_id"),
                result.getString("first_name"),
                result.getString("last_name"),
                result.getString("phone"),
                result.getString("address"));
    }

    @Override
    public void close() {
        // SQLite connections are opened and closed for each operation.
    }
}
