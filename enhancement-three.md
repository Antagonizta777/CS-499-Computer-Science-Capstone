---
layout: single
title: "Enhancement 3: Database Integration"
permalink: /enhancement-three/
---

### Artifact and focus

The CS-320 Contact Service keeps contacts only in memory. I selected this
artifact for database enhancement because it is a small, observable data model
that demonstrates persistence, constraints, and repository separation.

### Implemented improvement

The enhanced artifact uses SQLite with a JDBC repository. The `contacts` table
uses `contact_id` as a primary key and constrains field lengths. Inserts and
updates use parameterized SQL. The repository contract keeps SQL behind
persistence operations rather than inside contact validation or model logic.

SQLite was appropriate because it requires no external database server and
supports repeatable tests. Previous program work includes SQLite in a mobile
weight-tracking app, MongoDB in a Python dashboard, and MongoDB/Mongoose in
the Travlr full-stack application.

### Code example: parameterized database write

```java
String sql = "INSERT INTO contacts "
        + "(contact_id, first_name, last_name, phone, address) "
        + "VALUES (?, ?, ?, ?, ?)";
try (Connection connection = connect();
     PreparedStatement statement = connection.prepareStatement(sql)) {
    bind(statement, contact);
    statement.executeUpdate();
}
```

The question marks keep contact values separate from the SQL command. The
`bind` method supplies each field as a parameter, so user-provided text is
treated as data instead of SQL syntax. This is the database-specific
parameterized-query practice recommended by OWASP ([OWASP-2]). The try-with-
resources block also closes the statement and connection after the operation.

### Validation evidence

Three JUnit 5 SQLite integration tests passed:

1. A contact remains available after closing and reopening the repository.
2. A duplicate ID is rejected and the existing row is unchanged.
3. Updates, deletion, and missing-ID behavior work as designed.

The test database is created from a temporary file and deleted after the test.
The run produced zero failures and zero errors.

### Security and data-integrity reflection

The database adds constraints and parameterized statements, but it is not proof
of production security. It does not authenticate users, encrypt data at rest,
authorize access, or provide audit retention. Real contact data would require
those controls before deployment.

### Improvement learning

The repository abstraction made service behavior independent of a database
driver. The main challenge was separating model validation from database
constraints: both are valuable, but they serve different purposes. Validation
provides deliberate application errors; constraints protect the database if
another application writes directly to it.

This enhancement fully supports database and data-integrity outcomes and
partially or fully supports software engineering, testing, communication, and
security outcomes.

### Artifact files

- [SQLite repository implementation](https://github.com/Antagonizta777/CS-499-Computer-Science-Capstone/blob/main/artifacts/enhanced/src/main/java/edu/snhu/cs499/contact/SQLiteContactRepository.java)
- [Repository contract](https://github.com/Antagonizta777/CS-499-Computer-Science-Capstone/blob/main/artifacts/enhanced/src/main/java/edu/snhu/cs499/contact/ContactRepository.java)
- [SQLite JUnit tests](https://github.com/Antagonizta777/CS-499-Computer-Science-Capstone/blob/main/artifacts/enhanced/src/test/java/edu/snhu/cs499/contact/SQLiteContactRepositoryTest.java)

[Back to the portfolio]({{ '/' | relative_url }})
