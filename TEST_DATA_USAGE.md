# Test Data Usage Guide

## Overview

This project now uses a centralized test data management system that loads test data from JSON files instead of hardcoded values. This approach provides better maintainability, reusability, and flexibility for testing different scenarios.

## Test Data Structure

The test data is stored in `src/test/resources/testdata/testdata.json` with the following structure:

```json
{
  "testUsers": {
    "validUser": {
      "personalNumber": "11111111111",
      "amount": "1400",
      "percentage": 12.0,
      "serviceName": "GEL"
    },
    "invalidUser": {
      "personalNumber": "00000000000",
      "amount": "0",
      "percentage": 0.0,
      "serviceName": "INVALID"
    }
  },
  "searchTerms": {
    "validSearch": "თიბისი",
    "invalidSearch": "invalidsearchterm"
  },
  "urls": {
    "baseUrl": "https://tbcpay.ge/",
    "searchResultUrl": "https://tbcpay.ge/search-result/თიბისი"
  },
  "expectedResults": {
    "searchResult": "თიბისი ბანკი",
    "messageClass": "text-gray-500 mt-2 text-sm"
  }
}
```

## How to Use Test Data in Tests

### 1. Basic Usage

```java
@Test
public void myTest() {
    // Load test data
    TestData testData = new TestData(testDataManager);
    
    // Use test data
    homePage.openPage(testData.getBaseUrl());
    homePage.search(testData.getSearchTerm());
    
    // Get user data
    TestData.TestUser user = testData.getValidUser();
    servicePage.writeInPersonalNumberField(user.getPersonalNumber());
    servicePage.writeAmount(user.getAmount());
}
```

### 2. Scenario-Based Testing

```java
@Test
public void testWithDifferentScenarios() {
    TestData testData = new TestData(testDataManager);
    
    // Test with valid scenario
    TestData.TestUser validUser = testData.getUserForScenario("valid");
    
    // Test with invalid scenario
    TestData.TestUser invalidUser = testData.getUserForScenario("invalid");
    
    // Test with different search scenarios
    String validSearchTerm = testData.getSearchTermForScenario("valid");
    String invalidSearchTerm = testData.getSearchTermForScenario("invalid");
}
```

### 3. Available Methods

#### TestData Class Methods:
- `getBaseUrl()` - Get the base URL
- `getSearchTerm()` - Get the default search term
- `getResultUrl()` - Get the search result URL
- `getSearchResult()` - Get expected search result text
- `getMessageClass()` - Get expected message CSS class
- `getValidUser()` - Get valid user data
- `getInvalidUser()` - Get invalid user data
- `getUserForScenario(String scenario)` - Get user data for specific scenario
- `getSearchTermForScenario(String scenario)` - Get search term for specific scenario

#### TestUser Class Methods:
- `getPersonalNumber()` - Get personal number
- `getAmount()` - Get amount
- `getPercentage()` - Get commission percentage
- `getServiceName()` - Get service name

## Adding New Test Data

### 1. Update the JSON File

Add new data to `src/test/resources/testdata/testdata.json`:

```json
{
  "testUsers": {
    "newUser": {
      "personalNumber": "22222222222",
      "amount": "2000",
      "percentage": 15.0,
      "serviceName": "USD"
    }
  },
  "newSection": {
    "newValue": "new data"
  }
}
```

### 2. Update the TestData Class

Add corresponding fields and methods to `src/test/java/ge/tbcpay/tests/TestData.java`:

```java
// Add new field
private final TestUser newUser;

// Add to constructor
this.newUser = new TestUser(
    testData.get("testUsers").get("newUser").get("personalNumber").asText(),
    testData.get("testUsers").get("newUser").get("amount").asText(),
    testData.get("testUsers").get("newUser").get("percentage").asDouble(),
    testData.get("testUsers").get("newUser").get("serviceName").asText()
);

// Add getter method
public TestUser getNewUser() { return newUser; }
```

## Benefits of This Approach

1. **Centralized Data Management**: All test data is stored in one place
2. **Easy Maintenance**: Update test data without changing test code
3. **Reusability**: Same test data can be used across multiple test classes
4. **Scenario Testing**: Easy to test different scenarios (valid/invalid users)
5. **Environment Flexibility**: Different test data for different environments
6. **Type Safety**: Strongly typed access to test data
7. **Better Logging**: Clear logging of what test data is being used

## Configuration

The test data path is configured in `FrameworkConfig.java`:

```java
@Key("testDataPath")
@DefaultValue("src/test/resources/testdata")
String testDataPath();
```

You can override this by setting the system property or environment variable.

## Example Test Class

See `src/test/java/ge/tbcpay/tests/e2e/WholeTest.java` for a complete example of how to use the test data system.

## Troubleshooting

### Common Issues:

1. **Test data not loading**: Check that the JSON file exists and is valid JSON
2. **Null pointer exceptions**: Ensure all required fields are present in the JSON
3. **Compilation errors**: Make sure Jackson dependencies are included in pom.xml

### Debug Mode:

Enable debug logging to see detailed information about test data loading:

```bash
mvn test -DLOG_LEVEL=DEBUG
```

## Best Practices

1. **Keep JSON structure simple**: Avoid deeply nested structures
2. **Use descriptive names**: Make field names self-explanatory
3. **Validate data**: Add assertions to verify test data is loaded correctly
4. **Document changes**: Update this guide when adding new test data
5. **Use constants**: Define constants for commonly used scenario names
