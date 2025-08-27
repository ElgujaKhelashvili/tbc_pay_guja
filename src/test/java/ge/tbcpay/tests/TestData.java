package ge.tbcpay.tests;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import ge.tbcpay.util.TestDataManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * TestData class provides a clean interface for accessing test data from JSON files.
 * This class encapsulates the logic for loading and accessing test data,
 * making it easier to use across different test classes.
 */
public class TestData {
    private static final Logger log = LoggerFactory.getLogger(TestData.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    private final JsonNode testData;
    
    // Test data fields
    private final String baseUrl;
    private final String searchTerm;
    private final String resultUrl;
    private final String searchResult;
    private final String messageClass;
    private final TestUser validUser;
    private final TestUser invalidUser;
    
    /**
     * Constructor that loads test data from TestDataManager
     * @param testDataManager The TestDataManager instance
     * @throws RuntimeException if test data cannot be loaded
     */
    public TestData(TestDataManager testDataManager) {
        try {
            Object testDataObject = testDataManager.getTestData("testdata");
            if (testDataObject == null) {
                throw new RuntimeException("Failed to load test data from TestDataManager");
            }
            
            this.testData = objectMapper.valueToTree(testDataObject);
            
            // Extract all test data
            this.baseUrl = testData.get("urls").get("baseUrl").asText();
            this.searchTerm = testData.get("searchTerms").get("validSearch").asText();
            this.resultUrl = testData.get("urls").get("searchResultUrl").asText();
            this.searchResult = testData.get("expectedResults").get("searchResult").asText();
            this.messageClass = testData.get("expectedResults").get("messageClass").asText();
            
            // Extract user data
            JsonNode validUserNode = testData.get("testUsers").get("validUser");
            JsonNode invalidUserNode = testData.get("testUsers").get("invalidUser");
            
            this.validUser = new TestUser(
                validUserNode.get("personalNumber").asText(),
                validUserNode.get("amount").asText(),
                validUserNode.get("percentage").asDouble(),
                validUserNode.get("serviceName").asText()
            );
            
            this.invalidUser = new TestUser(
                invalidUserNode.get("personalNumber").asText(),
                invalidUserNode.get("amount").asText(),
                invalidUserNode.get("percentage").asDouble(),
                invalidUserNode.get("serviceName").asText()
            );
            
            log.info("Test data loaded successfully");
            
        } catch (Exception e) {
            log.error("Failed to load test data: {}", e.getMessage(), e);
            throw new RuntimeException("Test data loading failed", e);
        }
    }
    
    // Getters for test data
    public String getBaseUrl() { return baseUrl; }
    public String getSearchTerm() { return searchTerm; }
    public String getResultUrl() { return resultUrl; }
    public String getSearchResult() { return searchResult; }
    public String getMessageClass() { return messageClass; }
    public TestUser getValidUser() { return validUser; }
    public TestUser getInvalidUser() { return invalidUser; }
    
    /**
     * Get test data for a specific test scenario
     * @param scenario The test scenario name
     * @return TestUser object for the specified scenario
     */
    public TestUser getUserForScenario(String scenario) {
        switch (scenario.toLowerCase()) {
            case "valid":
            case "positive":
                return validUser;
            case "invalid":
            case "negative":
                return invalidUser;
            default:
                log.warn("Unknown scenario: {}. Returning valid user.", scenario);
                return validUser;
        }
    }
    
    /**
     * Get search term for a specific scenario
     * @param scenario The search scenario
     * @return Search term string
     */
    public String getSearchTermForScenario(String scenario) {
        switch (scenario.toLowerCase()) {
            case "valid":
            case "positive":
                return testData.get("searchTerms").get("validSearch").asText();
            case "invalid":
            case "negative":
                return testData.get("searchTerms").get("invalidSearch").asText();
            default:
                log.warn("Unknown search scenario: {}. Returning valid search term.", scenario);
                return testData.get("searchTerms").get("validSearch").asText();
        }
    }
    
    /**
     * Inner class representing a test user
     */
    public static class TestUser {
        private final String personalNumber;
        private final String amount;
        private final double percentage;
        private final String serviceName;
        
        public TestUser(String personalNumber, String amount, double percentage, String serviceName) {
            this.personalNumber = personalNumber;
            this.amount = amount;
            this.percentage = percentage;
            this.serviceName = serviceName;
        }
        
        // Getters
        public String getPersonalNumber() { return personalNumber; }
        public String getAmount() { return amount; }
        public double getPercentage() { return percentage; }
        public String getServiceName() { return serviceName; }
        
        @Override
        public String toString() {
            return String.format("TestUser{personalNumber='%s', amount='%s', percentage=%.1f, serviceName='%s'}", 
                personalNumber, amount, percentage, serviceName);
        }
    }
    
    @Override
    public String toString() {
        return String.format("TestData{baseUrl='%s', searchTerm='%s', validUser=%s}", 
            baseUrl, searchTerm, validUser);
    }
}
