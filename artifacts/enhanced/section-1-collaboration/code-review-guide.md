# Section 1: Collaborative Environments

## Review objective

Use a small pull request to make the Contact Service easier for another
developer and a nontechnical stakeholder to assess. Reviewers should be able
to understand the problem, the proposed behavior, its security assumptions,
and how to reproduce the checks without relying on the author's memory.

## Proposed pull-request workflow

1. Open a focused pull request that changes only the CS 499 artifact.
2. Include the problem, the design choice, trade-offs, security considerations,
   and the exact compile-and-check command in the description.
3. Ask one reviewer to evaluate behavior and another to focus on validation,
   data exposure, and tests when those reviewers are available.
4. Keep feedback specific to observable behavior. The author responds to each
   requested change and reruns the checks before asking for approval.
5. Record the actual review comments, decisions, and follow-up work here before
   using this artifact as evidence of a completed team review.

This workflow favors focused changes and actionable feedback, which makes
review easier to understand and resolve [Google-1].

## Reviewer checklist

- Does the model reject null, blank, overlong, and malformed input before it is
  stored?
- Does the directory reject duplicate IDs and report missing IDs clearly?
- Are updates validated before changing stored state?
- Can callers mutate the directory through a returned collection?
- Do tests cover valid values, invalid values, boundaries, and missing entries?
- Are trade-offs and remaining limitations explicit enough for a stakeholder?

## Design decision record

**Decision:** retain the original CS-320 files and add a separately namespaced
CS 499 implementation. Use an insertion-ordered hash map internally, return an
explicit optional lookup result, and keep contact data immutable.

**Reasoning:** this gives reviewers a direct comparison point without
overwriting the original artifact. The map improves ID-based lookup compared
with scanning a list; its iteration-order behavior also supports predictable
listing. An `Optional` communicates absence in the method type, and immutable
contacts prevent callers from changing stored values without validated
directory operations [Java-1] [Java-2].

**Trade-off:** this remains an in-memory, single-process contact directory.
It does not provide persistence, authentication, authorization, or encrypted
storage; those are separate requirements and must be designed before real
personal data is used.

## Evidence to complete before final submission

This repository currently contains no evidence of a human code review. Add
the actual review date, reviewer-approved feedback (with permission), the
author's response, and any resulting changes here. Do not present the
proposed workflow above as a review that has already happened.
