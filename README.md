# Java Unit Testing

## 📌 Overview
This project demonstrates unit testing of a Loan Eligibility Service and Banking ATM using Java and JUnit 5.

The objective is to validate business logic, identify edge cases, and detect potential bugs through structured unit testing.

## 🛠️ Tech Stack
- Java
- JUnit 5
- Maven
- IntelliJ IDEA
- Git & GitHub

## 🧪 Test Scenarios Covered

- Happy path testing
- Boundary value analysis
- Minimum income validation
- Minimum credit score validation
- Existing loan limit validation
- Negative input validation
- Zero value validation
- Multiple conditions failing simultaneously
- Bug identification and validation

## 🐞 Defect Identification

During testing, a missing validation was identified for negative existing loan counts.

The original implementation accepted negative loan counts, which could incorrectly approve an applicant.

This scenario was added as a negative test case to identify the defect.

## ▶️ How to Run the Tests

1. Clone the repository:

   ```bash
   git clone https://github.com/priotosh265/unite-testing.git
   ```

2. Open the project in IntelliJ IDEA.

3. Ensure Maven dependencies are downloaded.

4. Run the JUnit test class:

   `LoanEligibilityServiceTest.java`

## 🎯 Learning Objectives

- Understand Java unit testing.
- Write maintainable JUnit 5 test cases.
- Apply Boundary Value Analysis.
- Identify bugs and missing validations.
- Improve test coverage and code quality.

## 👨‍💻 Author

**Priotosh Das**

GitHub: https://github.com/priotosh265

LinkedIn: https://www.linkedin.com/in/priotosh-das/
