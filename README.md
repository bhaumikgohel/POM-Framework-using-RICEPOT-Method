# Free CRM Automation Framework (Enterprise Level)

Enterprise-level Selenium automation framework for Free CRM (ui.freecrm.com) using Java, Maven, TestNG, and advanced Page Object Model.

## Tech Stack
- **Core**: Java 21 (JDK 21)
- **Automation**: Selenium WebDriver 4.16.1 (ThreadLocal)
- **Testing Framework**: TestNG 7.9.0
- **Reporting**: Extent Reports 5.1.1 (Base64 Screenshots)
- **Logging**: Log4j2 (Console and File logging)
- **Build Tool**: Maven 3.9.12
- **Driver Management**: WebDriverManager
- **Configuration**: Properties-based management

## Framework Features & Architecture
- **ThreadLocal WebDriver**: Enables thread-safe parallel execution of tests.
- **Advanced POM**: Implemented using PageFactory and Page Chaining.
- **Global Page Objects**: Class-level initialization to reduce redundancy.
- **ElementUtil**: Dedicated utility class for repetitive Selenium actions and explicit waits.
- **BaseTest**: Centralized setup/teardown with configuration loading and ThreadLocal driver management.
- **TestNG Listeners**: Custom listener for live Log4j logging and automated Extent Report generation with Base64 failure screenshots.
- **Time-Stamped Reports**: Generates unique reports for every execution to maintain history.
- **Strict XPath**: All locators use high-quality, stable XPaths.
- **Configuration Management**: Centralized `config.properties` for URLs, credentials, and timeouts.

## Folder Structure
```text
src/main/java
  ├── com.crm.pages        # Page Objects (LoginPage, HomePage)
  ├── com.crm.reports      # Extent Report Management (ExtentManager)
  ├── com.crm.utils        # Utilities (ElementUtil, ConfigReader)
src/main/resources
  ├── config.properties    # Environment Variables (URL, Credentials)
  ├── log4j2.xml          # Logging Configuration
src/test/java
  ├── com.crm.listeners    # TestNG Listeners (Screenshots & Reporting)
  ├── com.crm.tests        # Test Classes (BaseTest, LoginPageTest)
Reports/                  # Time-stamped Extent Reports (.html)
logs/                    # Execution Logs (automation.log)
testng.xml                # Test Suite Execution Configuration
pom.xml                   # Maven Dependency & Plugin Management
```

## Execution Workflow

### Prerequisites
- JDK 21 installed
- Chrome Browser installed
- Maven (Local installation included in path `apache-maven-3.9.12/`)

### Step-by-Step Execution
1. **Configure Environment**: Update `src/main/resources/config.properties` with your credentials.
2. **Run Suite**:
   Execute the following command from the project root:
   ```powershell
   # Windows PowerShell
   $env:JAVA_HOME = "C:\Program Files\Java\jdk-21"; & ".\apache-maven-3.9.12\bin\mvn.cmd" test
   ```
   *Note: If Maven is in your system PATH, simply run `mvn test`.*

### Reports and Logs
- **Extent Report**: Unique time-stamped reports are stored in the `Reports/` folder (e.g., `ExtentReport_2026.02.08.21.58.38.html`).
- **Screenshots**: Failed tests automatically embed Base64-encoded screenshots into the Extent Report.
- **Console Logs**: Live execution logs appear in the terminal via Log4j.
- **Log Files**: Located in `logs/automation.log`.

## Framework Workflow Diagram
```mermaid
graph TD
    A[Start Suite] --> B[ConfigReader: Load config.properties]
    B --> C[BaseTest: setUp ThreadLocal Driver]
    C --> D[Navigate to Free CRM URL]
    D --> E[LoginPageTest: Initialize Global Page Objects]
    E --> F[Execute Test Methods]
    F --> G[ElementUtil: Handle Actions & Waits]
    G --> H{Test Result?}
    H -- Pass --> I[Listener: Log Success to Log4j]
    H -- Fail --> J[Listener: Capture Base64 Screenshot]
    J --> K[Log Error & Attach to Extent Report]
    I --> L[BaseTest: tearDown & Remove Driver]
    K --> L
    L --> M[Flush Extent Report to /Reports]
    M --> N[End Suite]
```
