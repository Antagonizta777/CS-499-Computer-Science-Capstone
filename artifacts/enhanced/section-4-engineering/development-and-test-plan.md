# Section 4: Development Practices and Tools

## Iterative development plan

This is a proposed schedule for completing and reviewing the artifact; it is
not a claim that the activities have already happened.

| Iteration | Work | Completion evidence |
| --- | --- | --- |
| 1. Establish contract | Confirm ID, name, phone, and address rules against the assignment requirements | Requirements and boundary table reviewed |
| 2. Implement model and index | Add immutable `Contact` and `ContactDirectory` without changing CS-320 originals | Sources compile; positive and duplicate checks pass |
| 3. Add defensive behavior | Validate every public input and protect internal collection state | Invalid-input, missing-ID, and snapshot checks pass |
| 4. Review and refine | Request peer review, resolve findings, rerun all checks | Actual review record and final command output captured |

Each iteration should end with a runnable program, focused feedback, and an
updated record of decisions. This keeps changes reviewable and makes failures
easier to localize [Google-1].

## Reproducible test procedure

From `CS499/`, compile all production and test Java files into a temporary
directory and run the check harness:

```sh
build_dir="$(mktemp -d)"
javac -d "$build_dir" $(find src/main/java src/test/java -name '*.java')
java -cp "$build_dir" edu.snhu.cs499.contact.ContactDirectoryChecks
rm -rf "$build_dir"
```

The harness uses no third-party dependencies. It is intentionally
self-contained so the artifact can be compiled with a JDK alone. It is not a
replacement for a full build pipeline, static analysis, integration testing,
or performance testing.

## Test matrix

| Area | Representative checks |
| --- | --- |
| Valid data | Construct contact at maximum allowed field lengths; add and retrieve |
| Input boundaries | Reject blank values, overlong ID/name/address, and phone values not containing exactly ten ASCII digits |
| Directory rules | Reject duplicate ID; find and delete an existing ID; report a missing ID |
| Updates | Validate replacement value before state changes; keep the ID unchanged |
| Encapsulation | Return an immutable snapshot and preserve insertion order |

Test categories are selected to cover normal, invalid, and boundary inputs,
rather than only the success path [ISTQB-1]. Record actual command output and
any failures fixed during development before submitting the final portfolio.

## Implementation status

The software-design, algorithm, and database enhancements are implemented
in the `src/main/java` and `src/test/java` trees. The CS-320 originals remain
unchanged. The SQLite tests verify reopening the database, duplicate rejection,
updates, deletion, and missing-ID behavior. The UI enhancement described in
the original capstone plan is not implemented because no desktop UI framework
or user workflow was present in the CS-320 artifact; it can be added as a
follow-on without changing the contact service contract.
