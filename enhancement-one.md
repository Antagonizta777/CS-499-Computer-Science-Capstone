---
layout: single
title: "Enhancement 1: Software Engineering and Design"
permalink: /enhancement-one/
---

### Artifact and focus

For my first enhancement, I plan to refine the CS 320 Contact Service as a well-structured, dependable Java component. The current project already separates the `Contact` model from service operations and uses JUnit 5 to test core behavior. My code review identified places where I can make that design more consistent: validation is repeated between constructors and setters, phone validation checks length but not numeric content, and a `null` contact passed to `addContact` is not handled deliberately.

### Planned improvement

I will centralize the contact-field rules so creation and updates enforce the same requirements. Phone numbers will be validated as exactly ten digits, and invalid service arguments will produce intentional, documented behavior. I will also clarify how operations should behave when a contact ID does not exist. The service and model will keep distinct responsibilities, while names and method behavior will make the API easier for another developer to understand.

### How I will demonstrate the outcome

I will add focused JUnit tests for valid boundary values, non-digit phone input, null service arguments, and failed updates. A failed update should leave the existing contact unchanged. I will run the complete suite after the refactor to check that existing behavior remains intact. The goal is not simply to add more code; it is to make the component's rules clear, consistent, and verifiable.

This work will demonstrate software engineering practices through modular design, input validation, maintainability, and automated testing. The final narrative will be updated to describe the implemented changes and test results once the enhancement is complete.

[Back to the portfolio]({{ '/' | relative_url }})
