# Finance Application Test Automation

Enterprise-grade Maven automation framework for the **Add Transaction** module of a Finance Application.

## Project Overview

The project demonstrates clean architecture for validating and creating immutable finance transaction records. It separates domain models, repository boundaries, business services, validation utilities, test data, and JUnit test suites.

## Technology Stack

- Java 25
- Apache Maven
- JUnit 5
- Mockito
- AssertJ
- JaCoCo
- SLF4J

## Prerequisites

- JDK 25 or later
- Maven 3.9 or later

Verify installation:

```powershell
java -version
mvn -version
```

## Setup

```powershell
mvn clean test
```

## Running Tests

Run the complete suite:

```powershell
mvn clean test
```

Run a specific test class:

```powershell
mvn -Dtest=TransactionServiceTest test
```

Run boundary tests:

```powershell
mvn -Dtest=TransactionBoundaryTest test
```

## Coverage

Coverage is reported for the main and test execution paths. A JaCoCo HTML report is generated during the Maven test lifecycle.

## HTML Test Reports

Surefire XML and text reports are generated in:

- `target/surefire-reports`

Generate the Maven Surefire HTML report:

```powershell
mvn surefire-report:report
```

Then open:

- `target/site/surefire-report.html`

## Framework Architecture

```text
src/main/java/com/finance
├── model          # Immutable transaction domain model
├── service        # Business orchestration and dependency injection
├── repository     # Persistence abstraction and in-memory implementation
├── exception      # Domain validation exception
├── constants      # Limits and validation messages
└── utility        # Validation and identifier utilities

src/test/java/com/finance
├── base           # Shared JUnit and Mockito setup
├── service        # Positive, negative, and boundary tests
├── data           # Reusable test-data factory
└── utility        # Utility unit tests
```

## Test Coverage Summary

- Valid transaction creation
- Maximum valid amount (1,000,000)
- Amount zero and negative amount
- Missing and blank categories
- Unauthorized user
- Amount above 1,000,000
- Description length above 250 characters
- Boundary amounts: 1, 1,000,000, 0, and 1,000,001