# Eljunto Automation Project Structure

This project is a Java-based automation framework using Appium and TestNG for testing the Eljunto Android application.

## Root Directory

```
eljunto_automation/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── (application code, if any)
│   └── test/
│       └── java/
│           ├── com/
│           │   ├── BaseLayer/
│           │   │   └── TestBase1.java
│           │   ├── PageLayer/
│           │   │   └── Profile_Page.java
│           │   └── TestLayer/
│           │       └── ProfileTest.java
│           └── (other test packages and classes)
│
├── Screenshots/
│   └── (screenshots saved by test runs)
│
├── test-output/
│   └── (TestNG/ExtentReports output)
│
├── pom.xml
│
├── README.md
│
└── docs/
    └── project_structure.md
```

## Key Packages & Files

- **com.BaseLayer**
  - `TestBase1.java`: Base test class. Handles driver and report setup/teardown.
- **com.PageLayer**
  - `Profile_Page.java`: Page Object Model (POM) for Profile page actions and elements.
- **com.TestLayer**
  - `ProfileTest.java`: TestNG test class for Profile page scenarios.
- **Screenshots/**
  - Stores screenshots taken during test execution.
- **test-output/**
  - Stores test reports (e.g., ExtentReports, TestNG reports).
- **pom.xml**
  - Maven build file with dependencies (Appium, Selenium, TestNG, ExtentReports, etc.).

## Typical Flow

1. **TestBase1** initializes the Appium driver and reporting.
2. **ProfileTest** (and other test classes) extend `TestBase1` and use page objects from `PageLayer`.
3. **Profile_Page** encapsulates all actions and elements for the Profile screen.
4. Screenshots and reports are generated during test execution.

---

**Note:**  
- Additional page objects and test classes can be added under `PageLayer` and `TestLayer` respectively.
- Utility classes, listeners, and configuration files (e.g., for Appium or TestNG) may also be present in a mature project.