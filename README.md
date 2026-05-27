# agentic-pr-test

Testing PR New

This repository now includes a sample Spring Boot project intended for PR review/testing exercises.

The service-layer code in `EmployeeService` is intentionally written with poor practices, such as:

- mutable shared in-memory state
- side effects in read methods
- duplicated conditional logic
- magic numbers and hardcoded rules
- weak error handling and inconsistent response structure

Run the app with:

```bash
mvn spring-boot:run
```
