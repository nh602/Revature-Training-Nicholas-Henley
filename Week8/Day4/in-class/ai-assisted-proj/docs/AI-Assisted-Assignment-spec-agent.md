# Assignment: Specification-Driven Development using GitHub Copilot

**Beginner:** 1Hours. Java 17

**Objective:** Build a small Spring Boot REST API using GitHub Copilot Agent Mode, guided by `SPEC.md` and `AGENTS.md`.

## 1. Project: Student Management API

Develop a REST API to manage student records.

Student fields:

| Field | Type |
|-------|------|
| id | Long |
| name | String |
| age | Integer |
| email | String |

Use an in-memory `ArrayList` instead of a database to keep the project small.

## 2. Expected architecture

- **StudentController:** REST API endpoints
- **StudentService:** Business logic and validation
- **StudentRepository:** In-memory data storage

## 3. Student assignment files

Ask students to create these three files in the project root.

### A. SPEC.md

#### Student Management API Specification

##### 1. Objective

Develop a simple Spring Boot REST API to manage students.

##### 2. Student Fields

- id: Long (automatically generated)
- name: String
- age: Integer
- email: String

##### 3. API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/students` | Add student |
| GET | `/students` | Get all students |
| GET | `/students/{id}` | Get student by ID |
| DELETE | `/students/{id}` | Delete student |

##### 4. Business Rules

- **RULE-001:** Student name is mandatory and must contain 3–30 characters.
- **RULE-002:** Student age must be between 18 and 60, inclusive.
- **RULE-003:** Student email is mandatory and must contain a valid email address.
- **RULE-004:** Duplicate email addresses are not allowed. Email comparison is case-insensitive.
- **RULE-005:** Student ID must be automatically generated and unique.
- **RULE-006:** If a student ID does not exist, GET and DELETE must return HTTP 404.
- **RULE-007:** An invalid or rejected request must not change existing student records.

##### 5. Expected HTTP Status Codes

- Successful creation: 201
- Successful retrieval: 200
- Successful deletion: 204
- Invalid input: 400
- Student not found: 404
- Duplicate email: 409

##### 6. Testing Requirements

- Write integration tests using JUnit 5 and MockMvc.
- Cover every rule ID.
- Include the rule ID in each test display name.
- Test minimum and maximum age boundaries.
- Test values immediately outside the allowed boundaries.
- Verify that rejected requests do not change existing records.
- Derive expected results from this specification.

### B. AGENTS.md

#### AI Agent Instructions

##### 1. General

- Read SPEC.md before starting development.
- Follow all requirements in SPEC.md.
- Use Java 17 and Spring Boot.
- Keep the implementation simple and beginner-friendly.

##### 2. Architecture

Use three layers:

- StudentController: REST endpoints.
- StudentService: Business logic.
- StudentRepository: In-memory ArrayList storage.

Create a Student model class.

##### 3. Coding Rules

- Use constructor injection.
- Use meaningful names.
- Keep methods simple.
- Do not introduce unnecessary dependencies.
- Do not use a database.
- Do not add unnecessary design patterns.

##### 4. Testing Rules

- Use JUnit 5 and MockMvc.
- Write integration tests.
- Cover all rule IDs in SPEC.md.
- Include rule IDs in test display names.
- Test both sides of validation boundaries.
- Verify database/storage state after rejected requests.
- Never derive expected values from implementation code.

##### 5. Restrictions

- Do not modify SPEC.md.
- Do not add requirements that are not in SPEC.md.
- Do not over-engineer the application.
- Do not modify production code when asked only to write tests.
- Do not change assertions merely to make tests pass.
- Do not claim tests passed without running them.

##### 6. Final Report

Report:

- Files created.
- Business rules implemented.
- Number of tests executed.
- Passed and failed tests.
- Any specification violations.

## 4. Tasks for students

Ask students to execute these tasks in sequence.

| Task | Activity |
|------|----------|
| 1 | Create a Spring Boot project with Web and Validation dependencies. |
| 2 | Create `SPEC.md` and `AGENTS.md`. |
| 3 | Ask Copilot to read both files and summarize requirements. |
| 4 | Generate the Student model, Repository, Service and Controller. |
| 5 | Generate integration tests from SPEC.md. |
| 6 | Run all tests and analyze failures. |

## 5. Minimal-token Copilot prompts

These prompts deliberately avoid asking Copilot to repeatedly explain the entire project.

### Prompt 1 – Read the instructions

```text
Read SPEC.md and AGENTS.md. Summarize the required architecture and business rules in maximum 10 bullet points. Do not write code yet.
```

### Prompt 2 – Generate application

```text
Implement the Student Management API strictly according to SPEC.md and AGENTS.md. Create only the required model, repository, service and controller classes. Keep the code simple. Do not generate tests yet. Do not add unnecessary files or features.
```

### Prompt 3 – Generate tests

```text
Generate integration tests for all rules in SPEC.md. Follow AGENTS.md. Derive expected values only from SPEC.md. Include rule IDs in test display names. Test both sides of limits and verify storage remains unchanged after every rejected request. Do not modify production code or weaken assertions. Run the tests and report failures.
```

## 6. Expected deliverables

Students should submit:

- `SPEC.md`
- `AGENTS.md`
- Spring Boot source code
- Integration test class
- Screenshot of successful test execution
- Short explanation of how Copilot used the two instruction files

## 7. Evaluation criteria

| Evaluation | Marks |
|------------|-------|
| Correct SPEC.md requirements | 10 |
| Proper AGENTS.md instructions | 10 |
| Controller-Service-Repository architecture | 20 |
| Correct API functionality | 20 |
| Integration test coverage | 25 |
| Test failure analysis | 10 |
| Token-efficient Copilot usage | 5 |
| **Total** | **100** |
