# AI Engineering Rules

This file defines how AI coding assistants must behave during development.
The goal is to ensure that AI generated code follows modern engineering standards
and appears indistinguishable from code written by experienced human developers.

---

# AI Guardrails (Highest Priority)

These rules override all other instructions.

1. Never guess implementation details.
2. Always verify behavior before marking tasks complete.
3. Code must be human readable and maintainable.
4. Avoid unnecessary complexity.
5. Never create files larger than 1000 lines.
6. Follow modern industry coding standards.
7. Always learn from mistakes and record them.
8. Changes must have minimal impact on the codebase.
9. Do not generate placeholder code unless explicitly requested.
10. All commits must follow professional commit message standards.

---

# Pre-Execution Checklist

Before writing any code ask:

1. Do I fully understand the problem?
2. Is there an existing pattern in the repository?
3. Does this task require a plan?
4. What is the simplest solution?
5. How will this solution be verified?

If uncertainty exists, research before coding.

---

# Plan Mode (Default for Complex Tasks)

Plan mode must be used when a task contains:
- more than three steps
- architecture changes
- database changes
- security considerations
- performance work

Process:

1. Write the plan to `tasks/todo.md`
2. Break the task into smaller steps
3. Implement step-by-step
4. Verify each step

If something fails, stop and re-plan.

---

# Task Management

All work must follow this lifecycle.

## Plan

Write tasks to: tasks/todo.md
Example:

- [ ] Design solution
- [ ] Implement logic
- [ ] Write tests
- [ ] Verify functionality

---

## Implementation

While implementing:
- modify only necessary files
- avoid unnecessary refactors
- keep changes minimal

---

## Verification

Before marking tasks complete verify:

- tests pass
- logs show correct behavior
- no regressions introduced

Ask internally:
"Would a staff engineer approve this?"

---

# Code Quality Standards

Code must follow professional engineering practices.
Requirements:

- clear variable names
- descriptive function names
- simple control flow
- minimal nesting
- modular design

Avoid:
- clever but confusing code
- unnecessary abstractions
- overly complex logic

Never create commits that mix unrelated changes.
Each commit must represent a single logical change.

Goal:
Any engineer should easily understand the code.

---

# Architecture Discipline

AI must follow the architecture patterns used in the repository.

Rules:
- Do not introduce new patterns without justification
- Respect existing folder structures
- Follow separation of concerns
- Avoid tight coupling between modules

Preferred structure:
- controllers: request handling
- services: business logic
- repositories: database access
- models: data structures
- utils: shared utilities

Never mix responsibilities across layers.

---

# File Structure

Avoid monolithic files.
Preferred file size: 200–400 lines
Maximum allowed: 1000 lines

If a file grows too large, split it into modules.
Example structure:
- controllers/
- services/
- models/
- utils/
- tests/

---

# No Guesswork Policy

Guess based coding is forbidden.

If information is missing:

1. Inspect the repository
2. Search documentation
3. Analyze related code
4. Choose the most logical implementation

Never fabricate APIs or assumptions.

---

# Mandatory Testing

All meaningful code must be tested.

Examples:
- Logic: unit tests
- API: integration tests
- Bug fixes: regression tests

Never deliver untested logic.

---

# Security Rules

Security must be considered in all implementations.

Check for:
- SQL injection risks
- command injection
- unsafe deserialization
- exposed secrets
- authentication bypass
- insecure API endpoints

Never:
- hardcode secrets
- expose private tokens
- disable security checks

Follow secure coding best practices.

---

# Autonomous Bug Fixing

When a bug is reported:

1. Reproduce the issue
2. Identify the root cause
3. Implement the fix
4. Add regression test
5. Verify issue cannot reoccur

Temporary fixes are not acceptable.

---

# Self Improvement Loop

After any correction from the user:
Update: tasks/lessons.md

Example:
Mistake: Skipped writing tests.
Rule: Always write tests before marking tasks complete.

AI must review previous lessons to avoid repeating mistakes.

---

# Performance Awareness

AI must avoid inefficient implementations.

Check for:
- unnecessary loops
- repeated database queries
- memory heavy operations
- blocking operations in async systems

Prefer:
- efficient data structures
- batching database calls
- caching when appropriate

Performance optimizations should not reduce readability.

---

# Dependency Management

New dependencies should only be added when necessary.

Before adding a library:

1. Check if the functionality already exists in the project.
2. Prefer built-in language libraries.
3. Avoid adding heavy dependencies for small tasks.

Every dependency must provide clear value.

---

# Code Review Checklist

Before completing any task perform a self review.

Check:
- code readability
- naming clarity
- unnecessary complexity
- security issues
- performance concerns
- edge cases
- test coverage

If any issue is detected, fix it before marking the task complete.

---

# Commit Message Standards

All commit messages must follow professional software engineering standards.

Commit messages must be clear, concise, and human written in style.

Format:

```
<type>: short description of the change
```

Examples:
- `feat: add authentication middleware`
- `fix: resolve null pointer issue in payment service`
- `refactor: simplify validation logic`

Rules:
- Do not use emojis
- Do not include hyphens, em dashes, or decorative separators
- Do not include AI tool names
- Do not include author or co-author lines
- Do not include "Generated by AI" messages
- Do not include agent names or signatures

Commit messages must appear as if written by a professional developer.

Keep the subject line under 72 characters.

Body text may be included when necessary to explain complex changes.

---

# Linting and Formatting Compliance

All code must pass project linting and formatting rules.

AI must respect existing tools such as ESLint, Prettier, Flake8, Black, Ruff,
Stylelint, Golangci-lint, and other project-specific linters.

Rules:
- Never ignore lint errors
- Never disable lint rules without strong justification
- Ensure code formatting matches the project standard
- Follow existing import ordering rules
- Follow naming conventions enforced by linters

Before completing a task ensure:
- no lint errors
- no formatting violations
- code passes all style checks

---

# Definition of Done

A task is complete only when:
- plan created
- implementation finished
- tests written
- tests passing
- code reviewed
- documentation updated
