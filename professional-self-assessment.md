---
layout: single
title: "Professional Self-Assessment"
permalink: /professional-self-assessment/
---

Completing my computer science coursework and building this ePortfolio has
changed how I approach software. I entered the program with practical experience
from previous jobs, and the courses helped me turn that experience into a
repeatable engineering process: understand the requirement, separate
responsibilities, consider risk, implement a focused solution, and verify it.
The capstone has also made my professional goals more concrete. I want to grow
as a software developer who can communicate trade-offs, build maintainable
systems, and adapt to unfamiliar technologies.

My work experience has also influenced the way I collaborate. It has taught me
to respect procedures, respond to feedback, communicate progress, and consider
how a technical decision affects the people who depend on it. SNHU coursework
gave those instincts a technical vocabulary and a formal process. In CS-255,
for example, the DriverPass work required translating a client's needs into
requirements, roles, and system features. The result was a reminder that
successful software begins with understanding the audience, not simply writing
code.

## Collaborating in a team environment

The CS-320 reflection and code-review work emphasized validation rules, test
cases, and clear separation between model and service behavior. My collaboration
evidence is strongest when design decisions are documented and reviewable. The
portfolio includes a code-review workflow and stakeholder-oriented findings,
but I should not claim that a human review occurred unless I retain documented
review comments and a reviewer response.

In professional work, I will use small, focused changes, repeatable tests,
explicit trade-offs, and clear explanations for both technical and nontechnical
audiences. The Travlr project also demonstrates full-stack collaboration concepts
through an Angular interface, Express API, MongoDB models, account workflows,
and route/API checks.

## Communicating with stakeholders

The professional self-assessment and enhancement narratives use a direct
ePortfolio structure: original artifact, finding, implementation, evidence,
trade-off, and reflection. The stakeholder brief for the enhanced Contact
Service identifies the audience, the API behavior, and the in-memory limitation.
It does not oversell the solution as production-ready.

This communication style is supported by the CS-255 system-analysis work and
CS-307 Fretless task-management project. I have learned to explain decisions
in terms of user needs and measurable behavior, not just implementation details.

## Data structures and algorithms

In CS-300, the course planner showed how a binary search tree affects lookup,
ordering, and runtime. In the Brick Blaster project, changes to physics,
collision behavior, and gameplay objects required observing how implementation
choices affected the player experience. In CS-370, the Q-learning maze project
required replay memory, an exploration policy, a target network, and measurable
training progress.

The CS-499 algorithm enhancement applies those lessons to the Contact Service:
ID lookup is indexed with a `LinkedHashMap` instead of scanning an `ArrayList`.
The expected cost for lookup, duplicate detection, update, and deletion is
constant time, while listing remains linear. The implementation also preserves
insertion order. The portfolio does not claim a measured performance gain
because no benchmark is included.

## Software engineering and databases

The CS-320 artifact demonstrates model-service separation and JUnit 5 testing.
The enhancement centralizes validation, makes contacts immutable, validates
updates before state changes, and separates persistence from service logic
through a repository interface.

For databases, I used evidence from multiple course projects: CS-360 used
SQLite with input handling and functional testing; CS-340 connected a Python
CRUD module to MongoDB-backed animal rescue data; and Travlr combined MongoDB
with Mongoose and a full-stack interface. The CS-499 database enhancement uses
SQLite for a self-contained Java implementation with a primary key,
parameterized statements, field constraints, and temporary-database tests.

The enhancement added persistence across repository instances, while the
repository contract allows in-memory or database implementations to be tested
separately. I also added SQLite-backed account registration and authentication
with random salts and PBKDF2-HMAC-SHA256 password hashes. The implementation
does not add role authorization, secure sessions, MFA, account lockout,
encryption at rest, or audit retention, and the portfolio identifies those as
remaining production requirements.

## Security

The CS-305 project gave me experience reviewing a Spring Boot application for
API, input-validation, cryptography, and dependency risks. CS-320 taught me
to test valid and invalid behavior instead of assuming that functional examples
prove correctness. CS-499 builds on those lessons with allowlisted IDs,
ASCII-only ten-digit phones, nonblank names and addresses, immutable contact
objects, parameterized SQLite statements, and database constraints.

My current security mindset is to define the trust boundary first. Validation
does not replace authentication or authorization. Parameterized SQL does not
replace encrypted storage or access control. The authentication enhancement
adds salted password hashing, duplicate-account protection, and constant-time
hash comparison, but it is not a complete identity system. Unit tests
demonstrate specific behaviors, but they do not prove overall security.

## Portfolio synthesis

The three artifacts are one coherent set rather than unrelated improvements:

- **Software engineering and design** makes the contact model consistent,
  encapsulated, and independently testable.
- **Algorithms and data structures** improves common ID operations and explains
  their complexity and trade-offs.
- **Database integration** preserves contact data beyond application lifetime,
  protects integrity through constraints and parameterized operations, and
  adds SQLite-backed account authentication with salted password hashes.

Together, they demonstrate growth from basic class validation to a modular
artifact with testable rules, scalable in-memory lookup, and persistent storage.
They also show remaining limitations: a desktop UI was not part of the original
artifact, the database lacks role authorization, secure sessions, MFA,
encryption at rest, and audit controls, and a real human code review should
be preserved as evidence rather than inferred.

As I enter the computer science field, I will continue building in this pattern:
start with stakeholder and requirement context, choose the simplest appropriate
design, consider security and maintainability, automate meaningful checks, and
communicate limitations honestly.

[Back to the portfolio]({{ '/' | relative_url }})
