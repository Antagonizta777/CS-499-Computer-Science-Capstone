# Section 5: Security Mindset

## Scope and assumptions

This artifact is a small, in-memory Java library. It has no network endpoint,
database, authentication, authorization, or persistent storage. It is not
ready to store real personal information. The threat considered here is
malformed or unexpected values reaching the model or directory API.

## Controls implemented

- **Validate at the boundary:** constructors validate all fields, while
  directory methods validate IDs and replacement values before they read or
  change stored state. OWASP recommends early server-side validation and
  allowlists where the input format is defined [OWASP-1].
- **Constrain identifiers:** IDs must be 1-10 ASCII letters, digits,
  underscores, or hyphens. This prevents control characters and delimiters
  from being accepted as IDs. The policy is explicit and should be checked
  with stakeholders.
- **Constrain phone values:** phone numbers must be exactly ten ASCII digits,
  matching the existing project requirement. This rule does not support
  international phone formats.
- **Prevent invalid partial updates:** contact objects are immutable.
  Replacement values are validated before a new object is stored, so a failed
  validation leaves the previous contact unchanged.
- **Limit accidental data exposure:** the directory does not log contact
  fields and does not return its mutable backing map. Listing provides an
  unmodifiable snapshot [Java-3].

## Residual risks and future requirements

Input validation does not authenticate a caller or authorize access to a
contact. It also does not protect data at rest. A production system would need
requirements and controls for access control, storage encryption, retention,
audit logging that avoids sensitive field values, transport security, and
privacy obligations. Those concerns are intentionally not represented as
solved by this in-memory example.

## Security checks

`ContactDirectoryChecks` verifies that null, blank, overlong, malformed, and
non-ASCII phone input is rejected, that invalid updates do not mutate a
contact, and that callers cannot modify the directory through a returned
list. These are focused input and encapsulation checks, not a penetration test
or proof of overall security.

The SQLite implementation adds parameterized SQL, a primary key, and database
checks for field lengths. Parameterized statements prevent caller input from
being interpreted as SQL syntax [OWASP-1]. Database constraints are a second
line of defense, but they do not authenticate a caller or authorize access.
