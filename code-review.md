---
layout: single
title: "CS 320 Code Review"
permalink: /code-review/
---

The CS 320 Contact Service is a small Java application built around a `Contact` model and a `ContactService`. The model validates contact fields when a contact is created or updated, while the service stores contacts in an `ArrayList` and supports adding, finding, deleting, and updating them. The repository includes JUnit 5 tests for valid contact creation, invalid values, field updates, duplicate IDs, deletion, and missing contacts.

This is a useful foundation: the model and service have separate responsibilities, input validation is tested, and the service's behavior is covered with focused unit tests. Reviewing the code against its stated requirements also revealed specific opportunities to improve correctness, maintainability, and scalability.

## Code review presentation

<video controls preload="metadata" style="width:100%;max-width:900px" aria-label="CS 320 code review presentation">
  <source src="{{ '/cs320_contact_service_intro (2).mp4' | relative_url }}" type="video/mp4">
  Your browser does not support embedded HTML5 video.
</video>

This is the code-review recording available for the portfolio. It is presented
here as a retrospective walkthrough rather than as a recording made before
the enhancements began. The recording and the written review should be used
together: the recording explains the observed code, while this page documents
the findings and completed follow-through.

## Review findings

1. **Phone validation checks length, not digits.** The constructor and setter accept any non-null, ten-character string. For example, letters or punctuation can pass despite the requirement describing a ten-digit phone number. I would validate that all ten characters are digits and add tests for both valid and non-numeric values.
2. **Some invalid service inputs fail indirectly.** `addContact` dereferences its argument without checking for `null`, so callers receive a `NullPointerException` rather than a deliberate, documented validation error. I would define the expected behavior and test it explicitly.
3. **Contact lookup and duplicate checks scan the list.** `getContact` and the duplicate-ID check each traverse the `ArrayList`, so these operations take linear time as the number of contacts grows. That is reasonable for a small in-memory exercise, but it is a limit worth addressing if the collection becomes larger.
4. **Validation rules are repeated.** Similar checks appear in the constructor and setters. Repeating the rules makes future changes easier to apply inconsistently. A small set of shared validation methods would keep the requirements in one place.
5. **Missing-record behavior needs to be explicit.** `getContact` returns `null`, and updates for an unknown ID silently do nothing. The existing tests establish that lookup behavior, but the service API should document whether updates should also be no-ops or report a missing contact.

## Testing opportunities

The tests cover important valid and invalid cases. I would extend them with boundary-valid values, ten-character non-digit phone values, `null` passed to service methods, and updates that fail validation without changing the contact. I would also add a test that makes the chosen missing-contact update behavior clear. These cases connect tests directly to the review findings rather than relying on a coverage percentage alone.

This review is based on the preserved original `Contact.java`,
`ContactService.java`, `ContactTest.java`, and `ContactServiceTest.java` files
in the [original CS-320 project repository](https://github.com/Antagonizta777/CS-320-Software-Test-Automation-QA).
Copies are also included in this ePortfolio under
[`Original and Enhanced Artifacts`]({{ '/artifacts/' | relative_url }}). The repository contains the Contact
implementation; my CS 320 reflection also discusses the broader Contact,
Task, and Appointment testing coursework.

## Completed enhancement plan

The findings led to three complementary enhancement areas. Each is implemented
as a separate artifact:

1. **Software engineering and design:** immutable contact objects, centralized
   validation, explicit update behavior, and a documented repository contract.
2. **Algorithms and data structures:** an insertion-ordered `LinkedHashMap`
   replaces list-based ID lookup in the in-memory implementation.
3. **Database integration:** a SQLite repository uses parameterized SQL,
   primary-key uniqueness, and database constraints to persist contacts.

The completed source and executable test evidence are available in the
[original and enhanced artifact library]({{ '/artifacts/' | relative_url }}).

[Back to the portfolio]({{ '/' | relative_url }})
