# TBC Pay Enterprise Test Automation Framework

## Overview

This is an enterprise-level test automation framework built with Java, Selenium WebDriver, TestNG, and Allure reporting. The framework is designed to provide robust, scalable, and maintainable test automation solutions for the TBC Pay application.

## 🚀 Features

### Core Framework Features
- **Multi-browser Support**: Chrome, Firefox, Safari, Edge
- **Grid Support**: Selenium Grid integration for parallel execution
- **Docker Support**: Containerized test execution
- **Environment Management**: Dev, QA, and Production configurations
- **Performance Monitoring**: Built-in performance tracking and thresholds
- **Comprehensive Logging**: Structured logging with configurable levels
- **Retry Logic**: Automatic test retry on failures
- **Parallel Execution**: Multi-threaded test execution

### Test Management
- **Page Object Model**: Clean separation of test logic and page interactions
- **Data-Driven Testing**: JSON-based test data management
- **Test Data Management**: Centralized test data handling
- **Screenshot Capture**: Automatic screenshots on test failures
- **Video Recording**: Optional video recording for debugging

### Reporting & Analytics
- **Allure Reports**: Rich HTML reports with screenshots and logs
- **Performance Metrics**: Test execution time tracking
- **Failure Analysis**: Detailed failure information and stack traces
- **Test Trends**: Historical test execution data

### Configuration Management
- **Property Files**: Environment-specific configurations
- **System Properties**: Runtime configuration overrides
- **Default Values**: Sensible defaults for all configurations
- **Validation**: Configuration validation and error handling

## 🏗️ Architecture

```
src/
├── main/java/ge/tbcpay/
│   ├── config/          # Configuration management
│   ├── core/            # Core framework components
│   ├── domain/          # Domain objects and models
│   ├── pages/           # Page Object Model classes
│   │   └── components/  # Reusable UI components
│   └── util/            # Utility classes
├── test/java/ge/tbcpay/
│   ├── tests/           # Test classes
│   │   └── e2e/         # End-to-end tests
│   └── BaseTest.java    # Base test class
└── resources/
    ├── framework.properties  # Default configuration
    ├── dev.properties        # Development environment
    ├── qa.properties         # QA environment
    ├── prod.properties       # Production environment
    └── testdata/             # Test data files
```

## 🛠️ Technology Stack

- **Java**: 21
- **Selenium WebDriver**: 4.23.0
- **TestNG**: 7.10.2
- **Allure**: 2.29.1
- **Maven**: 3.9.11
- **WebDriverManager**: 5.9.2
- **Lombok**: 1.18.38
- **Jackson**: 2.16.0
- **Apache Commons**: 3.14.0

## 📋 Prerequisites

- Java 21 or higher
- Maven 3.6 or higher
- Chrome/Firefox/Safari/Edge browser
- Git

## 🚀 Quick Start

### 1. Clone the Repository
```bash
git clone <repository-url>
cd tbc-pay-automation
```

### 2. Run Tests
```bash
# Run all tests
mvn clean test

# Run specific test suite
mvn clean test -DsuiteXmlFile=testng-e2e.xml

# Run with specific environment
mvn clean test -Denv=qa

# Run with specific browser
mvn clean test -Dbrowser=firefox

# Run in headless mode
mvn clean test -Dheadless=true
```

### 3. Generate Reports
```bash
# Generate Allure report
mvn allure:report

# Open Allure report
mvn allure:serve
```

## ⚙️ Configuration

### Environment Configuration
The framework supports multiple environments through property files:

- `framework.properties` - Default configuration
- `dev.properties` - Development environment
- `qa.properties` - QA environment  
- `prod.properties` - Production environment

### Runtime Configuration
Override configuration at runtime using system properties:

```bash
mvn test -Dbrowser=firefox -Dheadless=true -Denv=qa
```

### Key Configuration Properties

| Property | Description | Default |
|----------|-------------|---------|
| `browser` | Browser to use | `chrome` |
| `headless` | Headless mode | `false` |
| `environment` | Environment | `qa` |
| `explicitWaitSec` | Explicit wait timeout | `15` |
| `parallelExecution` | Enable parallel execution | `true` |
| `maxThreads` | Maximum parallel threads | `4` |
| `retryCount` | Test retry count | `2` |

## 📝 Writing Tests

### Test Structure
```java
@Epic("UI")
@Slf4j
public class WholeTest extends BaseTest {
    
    @Test
    public void wholeFlowTest() {
        // Test implementation
    }
}
```

### Page Object Model
```java
public class HomePage extends BasePage {
    
    @FindBy(css = ".search-input")
    private WebElement searchInput;
    
    public void search(String term) {
        type(searchInput, term);
    }
}
```

### Data-Driven Testing
```java
@Test(dataProvider = "testData")
public void testWithData(String personalNumber, String amount) {
    // Test using provided data
}
```

## 🔧 Framework Utilities

### TestDataManager
Manages test data from JSON files and environment properties.

### PerformanceMonitor
Tracks test execution performance and alerts on threshold violations.

### DriverFactory
Handles WebDriver initialization with advanced configuration options.

## 📊 Reporting

### Allure Reports
- Rich HTML reports with screenshots
- Test execution timeline
- Performance metrics
- Failure analysis
- Environment information

### Console Output
- Structured logging with configurable levels
- Performance summaries
- Test execution status

## 🚀 Advanced Features

### Parallel Execution
```xml
<suite name="Parallel Suite" parallel="methods" thread-count="4">
    <!-- Test configuration -->
</suite>
```

### Grid Execution
```bash
mvn test -DgridUrl=http://localhost:4444/wd/hub
```

### Docker Support
```bash
mvn test -DdockerEnabled=true -DdockerImage=selenium/standalone-chrome
```

## 🐛 Troubleshooting

### Common Issues

1. **WebDriver Issues**
   - Ensure browser is installed and up-to-date
   - Check WebDriverManager configuration

2. **Configuration Issues**
   - Verify property file syntax
   - Check environment variable overrides

3. **Performance Issues**
   - Monitor system resources
   - Adjust thread count and timeouts

### Debug Mode
```bash
mvn test -DlogLevel=DEBUG
```

## 📚 Best Practices

1. **Page Objects**: Keep page objects focused and maintainable
2. **Test Data**: Use external data files for test data
3. **Assertions**: Use descriptive assertion messages
4. **Logging**: Log important test steps and decisions
5. **Error Handling**: Implement proper error handling and recovery
6. **Performance**: Monitor test execution performance
7. **Maintenance**: Regular framework updates and maintenance

## 🤝 Contributing

1. Follow the existing code style
2. Add comprehensive tests for new features
3. Update documentation for changes
4. Ensure all tests pass before submitting

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

For support and questions:
- Create an issue in the repository
- Contact the development team
- Check the documentation and examples

---
