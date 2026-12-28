# Assignment 8 — Backend Testing and Code Quality

## Objective

Build and test a Student Grade REST API using JUnit 5, Mockito, MockMvc, JaCoCo, and SpotBugs.

## Grade calculation rules

| Marks | Grade |
|---:|---|
| 0–49 | FAIL |
| 50–74 | PASS |
| 75–100 | DISTINCTION |

Marks outside 0–100 are rejected.

## Run the project

Requirements: Java 17 and Maven.

```bash
mvn clean test
mvn spring-boot:run
```

Endpoint:

```http
GET http://localhost:8080/api/v1/students/1/grade
```

## Testing coverage

- **Parameterized tests:** Verify marks 0, 49, 50, 74, 75, and 100.
- **Validation tests:** Reject marks below 0 and above 100.
- **Mockito tests:** Mock the repository and verify service behavior.
- **MockMvc test:** Test the REST endpoint and JSON response.

## Generate reports

```bash
mvn clean test
mvn verify
mvn spotbugs:spotbugs
```

Report locations:

- JUnit: `target/surefire-reports/`
- JaCoCo: `target/site/jacoco/index.html`
- SpotBugs: `target/spotbugs.html`

Open the HTML reports in a browser.

## Understanding code coverage

JaCoCo measures which lines, instructions, branches, and methods were executed by tests.

**Coverage proves:**
- Which parts of the code were executed.
- Which branches were exercised.
- Which areas may need additional tests.

**Coverage does not prove:**
- That the application is completely bug-free.
- That every possible input was tested.
- That the expected business behavior is correct.
- That integration with external systems works correctly.

High coverage does not automatically mean high-quality tests.

## Code-quality findings

Review the SpotBugs report and classify actual findings:

| Severity | Meaning |
|---|---|
| Critical | Potential security or serious correctness issue |
| High | Major defect or reliability risk |
| Medium | Possible bug or maintainability concern |
| Low | Minor code-quality improvement |

Do not report assumed findings as actual defects. Record the finding, affected class, severity, and correction after running the scan.


