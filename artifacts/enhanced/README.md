# CS 499 Final Project: Contact Directory Enhancement

This portfolio artifact extends the CS-320 Contact Service while preserving
all original CS-320 files. The updated Java implementation is isolated under
`src/`; it is not a replacement for the original classes.

## Rubric sections

| Section | Artifact | Rubric evidence |
| --- | --- | --- |
| 1. Collaborative environments | [Code review guide](section-1-collaboration/code-review-guide.md) | A repeatable review workflow, contextual comments, and a decision record for stakeholder review. Add authentic peer-review evidence before submission. |
| 2. Professional communication | [Stakeholder brief and architecture](section-2-communication/stakeholder-brief.md) | Audience-specific explanation, API behavior, a visual component diagram, and presentation notes. |
| 3. Algorithmic solutions | [Algorithm analysis](section-3-algorithms/algorithm-analysis.md) | Pseudocode, complexity analysis, and the trade-off behind the indexed in-memory design. |
| 4. Computing practices and tools | [Development and test plan](section-4-engineering/development-and-test-plan.md) | Iterative schedule, reproducible checks, and focused test coverage. |
| 5. Security mindset | [Security design](section-5-security/security-design.md) | Explicit validation, threat assumptions, mitigations, and known limitations. |

The implementation consists of an immutable `Contact` model, an indexed
`ContactDirectory`, a SQLite persistence layer, and a SQLite authentication
repository using salted PBKDF2 password hashes. A dependency-free executable
test harness remains available for the original directory behavior. Code
comments use source keys such as `[OWASP-1]`; see [References](references.md)
for the full citations and the specific design choices each citation supports.

## Run the checks

From this directory, compile and run the implementation and checks with Java 11
or later:

```sh
build_dir="$(mktemp -d)"
javac -d "$build_dir" $(find src/main/java src/test/java -name '*.java')
java -cp "$build_dir" edu.snhu.cs499.contact.ContactDirectoryChecks
rm -rf "$build_dir"
```

The program prints a success message only after all checks pass. The test
harness uses synthetic contact data and does not log contact fields.

## Run database tests

The SQLite repository has JUnit 5 integration tests. Maven compiles the
enhancement and runs both the JUnit suite and the dependency-free harness:

```sh
mvn test
java -cp target/classes:target/test-classes \
  edu.snhu.cs499.contact.ContactDirectoryChecks
```
