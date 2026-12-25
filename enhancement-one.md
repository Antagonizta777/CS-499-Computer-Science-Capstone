---
layout: single
title: "Enhancement 1: Software Engineering and Design"
permalink: /enhancement-one/
---

### Artifact and focus

The original CS-320 Contact Service was created in August 2026. It separates a
`Contact` model from a service class and uses JUnit 5 tests. I selected it
because its small scope makes software-design decisions observable: validation
was repeated in constructors and setters, phone input was not checked for
numeric characters, and missing records or null inputs were not represented
consistently.

### Implemented improvement

The enhanced artifact centralizes validation in `Contact` and validates every
public directory and update argument before changing state. Contacts are
immutable, contact IDs cannot be replaced, and each update creates a validated
replacement object. The service behavior is separated from persistence through
`ContactRepository`, `InMemoryContactRepository`, and
`SQLiteContactRepository`.

The implementation also protects callers from mutable collection state by
returning `List.copyOf(...)` snapshots. It uses `Optional` for valid-but-missing
lookups instead of an ambiguous `null` return.

### Code example: validate before storing

```java
static String validatePhone(String value) {
    if (value == null || !PHONE.matcher(value).matches()) {
        throw new IllegalArgumentException("Phone must contain exactly 10 ASCII digits");
    }
    return value;
}
```

This method accepts only a ten-digit ASCII phone value and rejects invalid
input before it becomes part of a `Contact`. Applying validation at the model
boundary reduces the chance that different callers store inconsistent data;
the allowlist and length check follow OWASP input-validation guidance
([OWASP-1]). The constructor and update methods reuse this rule, so a failed
update cannot silently bypass the original requirement.

### How the enhancement improved the artifact

- The model and repository have distinct responsibilities.
- Creation and updates use the same field rules.
- IDs use an explicit ASCII allowlist.
- Phone values must contain exactly ten ASCII digits.
- Invalid updates leave stored state unchanged.
- Duplicate IDs fail with an intentional exception.
- SQLite persistence is kept behind a repository contract.

### Validation evidence

The dependency-free harness completed 39 checks covering boundaries, malformed
input, duplicate IDs, updates, deletion, missing contacts, and snapshot
encapsulation. Maven then ran 3 SQLite integration tests covering persistence
across repository instances, duplicate rejection, updates, deletion, and
missing records. No test failures or errors were reported.

### Reflection

The enhancement made the relationship between validation, object state, and
service behavior more explicit. The main challenge was avoiding a
surface-level refactor that left different rules in different layers. A
shared model constructor and defensive repository operations kept the behavior
consistent.

This work partially or fully meets the course outcomes for collaborative
communication, algorithmic design, industry-standard implementation, and
security. It meets the communication outcome through the stakeholder brief,
API behavior table, and architecture diagram. Peer-review evidence remains a
separate requirement to obtain from an actual reviewer.

### Artifact files

- [Enhanced Contact model](https://github.com/Antagonizta777/CS-499-Computer-Science-Capstone/blob/main/artifacts/enhanced/src/main/java/edu/snhu/cs499/contact/Contact.java)
- [In-memory repository](https://github.com/Antagonizta777/CS-499-Computer-Science-Capstone/blob/main/artifacts/enhanced/src/main/java/edu/snhu/cs499/contact/InMemoryContactRepository.java)
- [SQLite repository](https://github.com/Antagonizta777/CS-499-Computer-Science-Capstone/blob/main/artifacts/enhanced/src/main/java/edu/snhu/cs499/contact/SQLiteContactRepository.java)
- [Enhancement narrative and evidence](https://github.com/Antagonizta777/CS-499-Computer-Science-Capstone/tree/main/artifacts/enhanced)

[Back to the portfolio]({{ '/' | relative_url }})
