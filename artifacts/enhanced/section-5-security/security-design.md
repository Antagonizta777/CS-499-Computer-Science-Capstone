# Section 5: Security Mindset

## Scope and assumptions

This artifact is a small Java library. The contact directory is in memory and
the SQLite enhancement adds persistent contact and account records. The
authentication implementation verifies users; it does not provide a network
session, role model, or contact authorization. It is not ready to store real
personal information. The threats considered here are malformed values,
credential theft, duplicate accounts, and SQL injection.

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
- **Hash credentials rather than storing passwords:** account registration
  creates a cryptographically random 16-byte salt and derives a 32-byte
  PBKDF2-HMAC-SHA256 hash with 310,000 iterations. Login uses constant-time
  hash comparison. Username and password length rules are enforced before
  database operations [OWASP-3].

## Residual risks and future requirements

Input validation does not authorize access to a contact. Authentication also
does not provide account lockout, MFA, secure session cookies, transport
security, or password-reset recovery. A production system would need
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

The SQLite implementation adds parameterized SQL, primary keys, and database
checks for field lengths. Parameterized statements prevent caller input from
being interpreted as SQL syntax [OWASP-1]. The authentication repository
stores salts and hashes in a separate `users` table and never stores the
submitted password. Database constraints are a second line of defense, but
authentication alone does not authorize access to contact records.
