# Free CRM Automation Framework (Enterprise Level)

Enterprise-level Selenium automation framework for Free CRM (ui.freecrm.com) using Java, Maven, TestNG, and advanced Page Object Model.

## Tech Stack
- **Core**: Java 11
- **Automation**: Selenium WebDriver 4.16.1 (ThreadLocal)
- **Testing Framework**: TestNG
- **Reporting**: Extent Reports 5.1.1 (Base64 Screenshots)
- **Logging**: Log4j2 (Console and File logging)
- **Build Tool**: Maven
- **Driver Management**: WebDriverManager
- **Configuration**: Properties-based management

## Framework Features & Architecture
- **ThreadLocal WebDriver**: Enables thread-safe parallel execution of tests.
- **Advanced POM**: Implemented using PageFactory and Page Chaining.
- **Global Page Objects**: Class-level initialization to reduce redundancy.
- **ElementUtil**: Dedicated utility class for repetitive Selenium actions and explicit waits.
- **BaseTest**: Centralized setup/teardown with configuration loading and ThreadLocal driver management.
- **TestNG Listeners**: Custom listener for live Log4j logging and automated Extent Report generation with Base64 failure screenshots.
- **Strict XPath**: All locators use high-quality, stable XPaths.
- **Configuration Management**: Centralized `config.properties` for URLs, credentials, and timeouts.

## Folder Structure
```text
src/main/java
  ├── com.crm.pages        # Page Objects (LoginPage, HomePage)
  ├── com.crm.reports      # Extent Report Management
  ├── com.crm.utils        # Utilities (ElementUtil, ConfigReader)
src/main/resources
  ├── config.properties    # Environment Variables
  ├── log4j2.xml          # Logging Configuration
src/test/java
  ├── com.crm.listeners    # TestNG Listeners
  ├── com.crm.tests        # Test Classes (BaseTest, LoginPageTest)
testng.xml                # Test Suite Execution
pom.xml                   # Dependency Management
```

## Execution Workflow

### Prerequisites
- JDK 11 or higher
- Maven installed
- Chrome Browser

### Step-by-Step Execution
1. **Configure Environment**: Update `src/main/resources/config.properties` with your credentials.
2. **Clean and Build**:
   ```bash
   mvn clean install
   ```
3. **Run Suite via TestNG**:
   ```bash
   mvn test -DsuiteXmlFile=testng.xml
   ```

### Reports and Logs
- **Extent Report**: Check `extent-report.html` in the project root for detailed visual results. Click on failed cases to view encoded Base64 screenshots.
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
    L --> M[Flush Extent Report]
    M --> N[End Suite]
```
