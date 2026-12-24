---
layout: single
title: "Enhancement 2: Algorithms and Data Structures"
permalink: /enhancement-two/
---

### Artifact and focus

The CS 320 `ContactService` stores contacts in an `ArrayList`. Adding a contact checks for a duplicate ID by scanning the list, and finding a contact also scans the list. Both operations are linear in the number of contacts. This is simple and appropriate for a small in-memory example, but it gives me a concrete opportunity to apply what I learned about data structures and efficiency.

### Planned improvement

I plan to replace the list-based lookup with a map keyed by contact ID. A `LinkedHashMap` would allow direct ID-based access while preserving insertion order if that behavior is useful. The service can use the key to check for duplicates, find a contact, or remove one without repeating a full list scan. I will preserve the existing public operations and define how null and missing IDs are handled.

### How I will demonstrate the outcome

JUnit tests will verify that contacts can be added, found, updated, and deleted by ID; duplicate IDs are rejected; and the selected behavior for unknown IDs remains consistent. I will compare the algorithmic cost of list scans with map-based lookup and explain the tradeoff: map access is typically constant time, while a list scan grows with the number of contacts. I will avoid claiming a measured performance improvement unless I run a reproducible benchmark.

This enhancement will show how choosing a data structure based on access patterns can improve scalability without changing the user's expected service behavior. The final narrative will document the implementation and test results after the work is completed.

[Back to the portfolio]({{ '/' | relative_url }})
