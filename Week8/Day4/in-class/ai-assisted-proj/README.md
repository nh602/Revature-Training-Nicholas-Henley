# How Copilot Used SPEC.md and AGENTS.md

## SPEC.md: what to build

Copilot used the specification for the student fields, the four endpoints, the HTTP status codes and rules RULE-001 to RULE-007. I added a few details to the assignment's rules to settle unclear cases:

- Surrounding spaces do not count toward the name length.
- Age is mandatory.
- The email domain must contain a dot.
- An `id` sent in a POST request is ignored.

The integration tests take their expected results from these rules and include a rule ID in each test name.

## AGENTS.md: how to build it

Copilot followed the agent instructions to:

- use three layers (controller, service, in-memory `ArrayList` repository) and a `Student` model
- use constructor injection and no database
- write JUnit 5 and MockMvc integration tests
- check that rejected requests leave the stored students unchanged
- leave production code unchanged while writing the tests

## Result

34 tests run, 34 passed, 0 failed (33 integration tests and 1 application startup test). There were no failures to analyze, and the tests found no specification violations.

## Test Run

![Test run showing 34 tests run, 0 failures and BUILD SUCCESS](docs/tests.png)
