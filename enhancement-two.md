---
layout: single
title: "Enhancement 2: Algorithms and Data Structures"
permalink: /enhancement-two/
---

### Artifact and focus

The original CS-320 `ContactService` stores contacts in an `ArrayList`. Adding
a contact checks duplicate IDs by scanning the list, and finding a contact
also scans the list. This is appropriate for a small exercise but is a concrete
opportunity to apply data structures and algorithmic reasoning.

### Implemented improvement

The enhanced in-memory repository uses
`LinkedHashMap<String, Contact>`. ID lookup, duplicate detection, update
lookup, and deletion use the contact ID as the key. `LinkedHashMap` preserves
insertion order for repeatable listing.

### Code example: index by contact ID

```java
private final Map<String, Contact> contacts = new LinkedHashMap<>();

public synchronized Optional<Contact> findById(String contactId) {
    Contact.validateContactId(contactId);
    return Optional.ofNullable(contacts.get(contactId));
}
```

Each map entry associates a contact ID key with its `Contact` value.
`findById` validates the requested ID, retrieves its value with
`contacts.get(contactId)`, and wraps a missing result as `Optional.empty()`.
Unlike the original `ArrayList` loop, this does not inspect contacts one by
one. `LinkedHashMap` also keeps insertion order for stable listings. Java
documents expected constant-time basic operations when hash values are
properly dispersed; this is expected complexity, not a benchmark result
([Java-1]). `Optional` represents a valid ID with no matching contact without
returning `null` ([Java-2]).

| Operation | Original ArrayList | Enhanced LinkedHashMap |
| --- | --- | --- |
| Add and duplicate check | O(n) | Expected O(1) |
| Find by ID | O(n) | Expected O(1) |
| Update by ID | O(n) | Expected O(1) |
| Delete by ID | O(n) | Expected O(1) |
| List | O(n) | O(n) |

The analysis does not claim a measured benchmark. It distinguishes expected
hash-map behavior from a measured performance improvement.

### Validation evidence

The 39-check harness verifies add, find, duplicate, update, delete, missing-ID,
list-order, and snapshot behavior. JUnit 5 tests also cover SQLite operations.
The implementation is reproducible without a graphical interface.

### Reflection

The challenge was preserving familiar service behavior while changing storage.
Centralizing key validation and using `Optional` made missing results explicit
and prevented update code from silently using inconsistent behavior.

This enhancement fully supports the algorithm and data-structures outcome and
partially or fully supports software engineering, testing, communication, and
security outcomes.

### Artifact files

- [Algorithm and complexity analysis](https://github.com/Antagonizta777/CS-499-Computer-Science-Capstone/blob/main/artifacts/enhanced/section-3-algorithms/algorithm-analysis.md)
- [Directory implementation](https://github.com/Antagonizta777/CS-499-Computer-Science-Capstone/blob/main/artifacts/enhanced/src/main/java/edu/snhu/cs499/contact/ContactDirectory.java)
- [In-memory repository](https://github.com/Antagonizta777/CS-499-Computer-Science-Capstone/blob/main/artifacts/enhanced/src/main/java/edu/snhu/cs499/contact/InMemoryContactRepository.java)

[Back to the portfolio]({{ '/' | relative_url }})
