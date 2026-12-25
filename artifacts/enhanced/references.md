# References

The bracketed keys below are used as in-text citations in the code and
portfolio documents.

- **[Java-1]** Oracle. (n.d.). *LinkedHashMap (Java SE 17 & JDK 17)*.
  https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/LinkedHashMap.html
  Supports choosing an insertion-ordered hash map: it maintains predictable
  encounter order and provides expected constant-time basic operations when
  hash values are properly dispersed.
- **[Java-2]** Oracle. (n.d.). *Optional (Java SE 17 & JDK 17)*.
  https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Optional.html
  Supports using an explicit return type for a lookup that may have no result,
  rather than returning `null`.
- **[Java-3]** Oracle. (n.d.). *List (Java SE 17 & JDK 17)*.
  https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/List.html
  Supports returning an unmodifiable snapshot using `List.copyOf`.
- **[OWASP-1]** OWASP Foundation. (n.d.). *Input Validation Cheat Sheet*.
  https://cheatsheetseries.owasp.org/cheatsheets/Input_Validation_Cheat_Sheet.html
  Supports validating untrusted input as early as possible, applying
  allowlists where appropriate, and checking format and length.
- **[OWASP-2]** OWASP Foundation. (n.d.). *SQL Injection Prevention Cheat Sheet*.
  https://cheatsheetseries.owasp.org/cheatsheets/SQL_Injection_Prevention_Cheat_Sheet.html
  Supports using parameterized queries so values are treated as data rather
  than executable SQL syntax.
- **[OWASP-3]** OWASP Foundation. (n.d.). *Password Storage Cheat Sheet*.
  https://cheatsheetseries.owasp.org/cheatsheets/Password_Storage_Cheat_Sheet.html
  Supports salted, adaptive password-hashing algorithms and avoiding plaintext
  or reversible password storage.
- **[Google-1]** Google. (n.d.). *Google Engineering Practices: Code Review*.
  https://google.github.io/eng-practices/review/
  Supports focused, understandable changes and clear, actionable review
  feedback.
- **[ISTQB-1]** International Software Testing Qualifications Board. (2018).
  *Software testing: An ISTQB-BCS certified tester foundation guide* (4th ed.).
  Supports representative positive, negative, and boundary-value test cases.

The Java and OWASP sources support the implementation choices directly. The
Google and ISTQB sources support the collaboration and testing practices
described in the portfolio documents; they do not claim that an external
review or certification has already occurred.
