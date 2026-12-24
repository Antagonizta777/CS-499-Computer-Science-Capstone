---
layout: single
title: "Enhancement 3: Database Integration"
permalink: /enhancement-three/
---

### Artifact and focus

The CS 320 Contact Service keeps its contacts in an in-memory `ArrayList`. That makes the current program straightforward to test, but its data is lost when the application stops. I plan to extend the artifact with persistent database storage so contact records can be saved and retrieved across application runs.

### Planned improvement

I will separate persistence from the service's business rules by introducing a repository interface and a database-backed implementation. A relational contacts table can use `contactId` as its primary key and store the validated name, phone, and address fields. Database operations will use parameterized statements, and schema constraints will reinforce important data-integrity rules. The service should continue to depend on a clear repository contract rather than embedding SQL in its business methods.

My prior work provides relevant context: I have used SQLite in an Android weight-tracking app, MongoDB in a Python data dashboard, and MongoDB/Mongoose in the Travlr full-stack application. This enhancement will let me apply that database experience to the Java service while keeping the implementation appropriate to the artifact.

### How I will demonstrate the outcome

I will test both service behavior and persistence: valid contacts should be saved and retrieved, duplicate IDs should be rejected, invalid input should not be stored, and data should remain available after reopening the database. I will use integration tests with an isolated test database so the results are repeatable and do not depend on personal data or a production database.

This enhancement will demonstrate database design, persistence, data integrity, and testing across application layers. The final narrative will be revised to report the actual database choice, implementation, and test evidence after the enhancement is complete.

[Back to the portfolio]({{ '/' | relative_url }})
