# ATM System - Unit and Integration Tests

This document explains how to set up and run the test suite for the ATM system.

## Test Files Created

### Unit Tests

1. **AccountTest.java** - Tests the Account class
   - Account creation
   - Deposit operations
   - Withdraw operations
   - Transfer operations
   - Balance validation

2. **UserTest.java** - Tests the User class
   - User creation
   - Password authentication (correct/incorrect)
   - Case-sensitivity of passwords
   - Getters

3. **UserRepositoryTest.java** - Tests data loading
   - Loading users from JSON
   - Loading technicians from JSON
   - Specific user validation (user1, test)
   - Specific technician validation (tech1)

4. **AuthenticationServiceTest.java** - Tests authentication service
   - User loading
   - Logout functionality
   - Login state validation

### Integration Tests

**ATMSystemIntegrationTest.java** - End-to-end workflow tests
   - User login with valid credentials
   - User login with different accounts (user1, test)
   - Invalid credential rejection
   - Technician login
   - Login/logout flow
   - Balance operations after login
   - Deposit after login
   - Withdraw after login
   - Multiple user account isolation

## Setup Instructions

### Step 1: Download JUnit Library

Download JUnit 4 and Hamcrest:
- junit-4.13.jar: https://github.com/junit-team/junit4/releases
- hamcrest-core-1.3.jar: https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar

### Step 2: Create lib Folder

In the project root directory (same level as run.bat), create a folder named `lib`

### Step 3: Place JAR Files

Place both JAR files in the `lib` folder:
```
ATMV1 - Copy - Copy\
  lib\
    junit-4.13.jar
    hamcrest-core-1.3.jar
```

### Step 4: Run Tests

Execute the test batch file:
```
run_tests.bat
```

## Expected Test Results

When all tests pass, you should see output similar to:

```
Time: 0.123s

OK (25 tests)
```

## Test Coverage

- **Account Operations**: 8 tests
  - Balance management
  - Deposit/Withdraw validation
  - Transfer functionality

- **User Management**: 5 tests
  - Authentication logic
  - Password validation
  - Account association

- **Data Access**: 5 tests
  - JSON parsing
  - User/Technician loading
  - Data validation

- **Authentication Service**: 4 tests
  - Login/Logout flows
  - Session management

- **Integration**: 9 tests
  - Complete user workflows
  - Multi-user scenarios
  - State management

**Total: 31 Tests**

## Running Individual Test Classes

To run a specific test class:

```bash
javac -d bin -cp bin;lib\junit-4.13.jar;lib\hamcrest-core-1.3.jar src\AccountTest.java
java -cp bin;lib\junit-4.13.jar;lib\hamcrest-core-1.3.jar org.junit.runner.JUnitCore AccountTest
```

## Test Credentials

Tests use these valid credentials:
- **User**: user1 / pass1 (Balance: 23.0)
- **User**: test / test (Balance: 100.0)
- **Technician**: tech1 / pass2

## Notes

- Tests use ByteArrayInputStream to simulate user input
- Tests are isolated and don't depend on each other
- Each test resets state via @Before setup
- JSON file is read from src/Resources/accounts.json
- All financial amounts use double precision with 0.01 tolerance

## Troubleshooting

**Issue**: Tests fail to compile
- Solution: Ensure junit-4.13.jar and hamcrest-core-1.3.jar are in the lib folder

**Issue**: "Class not found" error
- Solution: Verify source files are in src/ folder and compiled to bin/ folder

**Issue**: "File not found" for accounts.json
- Solution: Ensure run_tests.bat is executed from the project root directory

## Continuous Integration

These tests can be integrated into CI/CD pipelines (Jenkins, GitHub Actions, etc.) by:

```bash
javac -d bin -cp bin;lib\junit-4.13.jar;lib\hamcrest-core-1.3.jar src\*.java
java -cp bin;lib\junit-4.13.jar;lib\hamcrest-core-1.3.jar org.junit.runner.JUnitCore AccountTest UserTest UserRepositoryTest AuthenticationServiceTest ATMSystemIntegrationTest
```
