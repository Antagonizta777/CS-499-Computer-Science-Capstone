# Section 3: Algorithmic Solution

## Problem and choice

The service needs to add, find, update, delete, and list contacts by a unique
ID. The original implementation searches a list one record at a time. The
updated implementation uses `LinkedHashMap<String, Contact>`: the ID is the
key, and the map preserves insertion order. Java documents expected
constant-time basic map operations when hash values are properly dispersed;
this is expected performance, not a worst-case guarantee [Java-1].

## Pseudocode

```text
ADD(contact):
    reject contact if absent
    validate contact fields
    if ID is already indexed: reject duplicate
    store contact under ID

FIND(id):
    validate ID syntax and length
    return indexed contact if present, otherwise explicit absence

UPDATE(id, field):
    validate ID and replacement field before mutation
    if ID is absent: report no update
    replace the immutable contact value under the same ID

DELETE(id):
    validate ID
    remove the indexed value and report whether one existed
```

## Complexity and trade-offs

| Operation | Original list scan | Indexed implementation |
| --- | --- | --- |
| Add, including duplicate detection | O(n) | Expected O(1) |
| Find by ID | O(n) | Expected O(1) |
| Delete by ID | O(n) | Expected O(1) |
| Update by ID | O(n) | Expected O(1) |
| List in insertion order | O(n) | O(n) |
| Additional storage | O(n) records | O(n) records plus hash-table index |

The speedup is appropriate when ID-based operations are common. A list may be
simpler for very small collections, and hash-table operations can degrade if
hash values are poorly dispersed. The insertion-order guarantee is useful for
stable output but is not a substitute for an explicit sort when a different
ordering is required [Java-1].

## Test implications

The executable checks exercise duplicates, missing IDs, update behavior,
insertion order, and validation boundaries. Positive, negative, and boundary
cases are deliberate because each checks a distinct region of the input
contract [ISTQB-1]. Complexity claims describe the data structure's expected
behavior; the test harness checks functional correctness, not benchmark
performance.

## Implementation evidence

The runnable implementation is in
`src/main/java/edu/snhu/cs499/contact/ContactDirectory.java`. It uses
`LinkedHashMap` for ID indexing and insertion-order listing. The repository
contract also separates this in-memory data structure from SQLite persistence,
so the implementation can demonstrate the algorithmic enhancement without
coupling it to a database driver.
