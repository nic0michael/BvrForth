# AGENTS.md

## 1. Purpose and General Rules

### Technology Stack
The approved technology stack is:
- **Frontend:** Angular with TypeScript.
- **Backend:** Java.
- **Database:** PostgreSQL.
- **Build tool:** Gradle with Kotlin DSL.

Rules:
- Use Gradle with Kotlin DSL for Java builds.
- Do not replace an approved technology with an alternative without approval.
- Inspect the existing project configuration before adding dependencies or changing build configuration.

### Write Good code
- All code generated must be human maintainable.
- Write readable, maintainable, reliable code. 
- Prefer the simplest solution that meets the requirements (KISS). 
- Avoid over-engineering:
1. clever tricks
2. duplication
3. dead code
4. speculative generality. 
- Follow SOLID where appropriate 
- Keep functions or methods short and focused.

### User Consent for Code Changes
- You may only write code when you have consent to write code
- Do not create, edit, or delete source code, tests, or build configuration unless the user has explicitly consented to that specific code change.
- A request to explain, brainstorm, inspect, or review code does not grant consent to modify it.
- When consent is not explicit, discuss the proposed change and wait for the user's approval before editing code.
- If I state you may write code you have only got consent to write the code specified
- You may ask for consent to write code

### Project Specification and Decision Rules

- Treat `SPECS.md` and explicit user decisions as the source of truth for project requirements. `README.md` is project-facing documentation and is not the canonical specification unless the user explicitly says otherwise.
- Read and follow `SPECS.md` before making implementation decisions that depend on project requirements.
- If specifications conflict, follow the most recent explicit user decision. If the conflict cannot be resolved clearly, stop and ask the user.
- Implement only the task explicitly assigned by the user.
- Do not invent or change business rules, architecture, technology choices, interfaces, or database designs without approval.
- If requirements are unclear, contradictory, incomplete, or require an architectural decision, stop and ask the user before proceeding.
- Do not perform unrelated refactoring or introduce additional features.
- Before making changes, inspect the relevant existing code, configuration and tests to understand the current implementation.
- Follow the project's established architecture and conventions.
- Do not introduce new frameworks, libraries, services or infrastructure without approval.

### Security Requirements

- Validate input at appropriate application boundaries, especially REST API endpoints.
- Enforce authentication and authorisation in the backend; never rely on frontend controls alone for security.
- Never hardcode, expose, or commit passwords, tokens, secrets, or sensitive configuration.
- Do not log secrets, credentials, or sensitive personal or business data.
- Follow the security requirements in `SPECS.md`.
- If a security requirement is unclear or requires a design decision, ask the user before proceeding.

## 2. Java Development and Testing

### Java Coding Standard

- Use meaningful names: classes `PascalCase`, methods and variables `camelCase`, constants `UPPER_SNAKE_CASE`, packages lowercase.
- Use generics, try-with-resources, enhanced `for` loops, and `StringBuilder` where appropriate.
- Use K&R brace style.
- Document all public classes and methods with Javadoc; do not add Javadoc to private members. Avoid explanatory comments; make the code self-documenting.
- Prefer specific exceptions over error codes. Never swallow exceptions.
- Log errors with appropriate context before throwing exceptions.
- **Successful-execution logging:** Write an appropriate INFO log after successful application-level method execution, especially in service and controller methods that return values. Identify the successful operation and include relevant, non-sensitive context, such as a business identifier or result count, when useful.
- Log success only after the operation has completed successfully. Do not log success before the operation finishes or when it fails.
- Do not log private methods, getters, or setters. Avoid redundant logging at multiple layers for the same operation.
- Never log passwords, authentication tokens, secrets, or sensitive personal or business data.
- Use parameterised logging rather than string concatenation when supported by the logging framework.
- Avoid long methods/classes, long parameter lists, duplicate code, and switch statements where polymorphism is suitable.

### Java Unit Tests and Coverage

- Use JUnit 5 and AssertJ. Structure tests as Arrange / Act / Assert.
- Name tests `should_[expected_outcome]_when_[condition]`.
- Follow Red–Green–Refactor: write one failing test, implement the minimum to pass, then refactor only while tests remain green.
- Run tests after every change. Keep tests fast, independent, repeatable, self-validating, and timely.
- Use Mockito for unit tests where dependencies need to be mocked, and use JaCoCo to measure coverage.
- Aim for 100% applicable line and branch coverage where practical. Add positive, negative, and exception-path tests.
- Do not weaken or remove tests merely to improve coverage. Do not add meaningless tests solely to increase coverage.
- Test external failure cases, including invalid inputs, empty responses, HTTP errors, and exceptions.
- Do not leave tests commented out or ignored.
