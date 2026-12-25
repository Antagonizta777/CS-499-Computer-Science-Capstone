# Section 2: Professional Communication

## Stakeholder brief

The CS-320 Contact Service stores contact records and finds them by ID. Its
original service scans an `ArrayList`; a lookup can therefore inspect every
record when the requested ID is last or absent. The CS 499 version keeps the
same small contact-directory problem but indexes records by ID. This reduces
expected lookup work as the directory grows, while preserving insertion order
for predictable listing [Java-1].

The new implementation validates contact values when a `Contact` is
constructed and again before directory updates. It returns an explicit
`Optional` when a valid ID is not found, and it does not expose its mutable
internal collection [Java-2] [Java-3] [OWASP-1].

## Component view

```mermaid
flowchart LR
    Client[Calling application] -->|validated Contact| Directory[ContactDirectory]
    Directory -->|key: contact ID| Index[LinkedHashMap]
    Index -->|immutable value| Model[Contact]
    Directory -->|Optional Contact / boolean result| Client
    Checks[ContactDirectoryChecks] -->|exercise public behavior| Directory
    Checks -->|exercise validation| Model
```

## API behavior

| Operation | Result | Invalid or absent input |
| --- | --- | --- |
| `add(contact)` | Stores a new contact | Rejects null and duplicate IDs |
| `findById(id)` | `Optional<Contact>` | Rejects malformed IDs; valid but missing IDs return `Optional.empty()` |
| `deleteById(id)` | `true` if removed, otherwise `false` | Rejects malformed IDs |
| `updateFirstName/LastName/Phone/Address(id, value)` | `true` if updated, otherwise `false` | Validates both arguments before changing state |
| `list()` | Unmodifiable insertion-ordered snapshot | Does not expose the backing map |

The phone rule intentionally follows the existing artifact's ten-digit
requirement. The ID and field-length rules are described in the security
section so stakeholders can approve or revise them before production use.

## Short presentation notes

1. Start with the problem: repeated ID lookups in a list get slower as entries
   accumulate.
2. Show the architecture diagram and explain why the index is private.
3. Demonstrate a successful lookup, a duplicate-ID rejection, and a missing
   lookup.
4. Explain the trade-off: this improves in-memory lookup but does not add
   persistence or access control.
5. Close with the test command and the security limitation that real contact
   data must not be used until storage and access controls are designed.
