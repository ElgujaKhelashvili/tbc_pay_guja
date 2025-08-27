package ge.tbcpay.tests.e2e;

import ge.tbcpay.BaseTest;
import ge.tbcpay.tests.TestData;
import io.qameta.allure.Epic;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("UI")
public class WholeTest extends BaseTest {
    private static final Logger log = LoggerFactory.getLogger(WholeTest.class);
    // Test data instance
    private TestData testData;

    @Test
    public void wholeFlowTest() {
        // Load test data
        testData = new TestData(testDataManager);
        
        log.info("Starting whole flow test with data: {}", testData);

        // Step 1: Open home page
        homePage.openPage(testData.getBaseUrl());
        Assert.assertTrue(homePage.isLoaded(), "HomePage should be loaded");

        // Step 2: Perform search
        homePage.search(testData.getSearchTerm());

        // Step 3: Navigate to result page
        resultPage.openPage(testData.getResultUrl());
        Assert.assertTrue(resultPage.isLoaded(), "ResultPage should be loaded");
        
        // Step 4: Click on search result
        resultPage.clickOnItem(testData.getSearchResult());
        
        // Step 5: Fill personal number
        TestData.TestUser user = testData.getValidUser();
        servicePage.writeInPersonalNumberField(user.getPersonalNumber());

        // Step 6: Verify message text
        String messageText = servicePage.getMessageText();
        Assert.assertEquals(messageText, testData.getMessageClass(), "Message class should match expected value");

        // Step 7: Submit and wait for service selection
        servicePage.clickSubmitButton();
        servicePage.waitSelectorServiceToAppear();
        
        // Step 8: Select service
        servicePage.selectService(user.getServiceName());

        // Step 9: Enter amount and verify commission
        servicePage.writeAmount(user.getAmount());
        boolean isCommissionCorrect = servicePage.checkIfCommissionsCorrect(
            Double.parseDouble(user.getAmount()), 
            user.getPercentage()
        );
        Assert.assertTrue(isCommissionCorrect, "Commission is not correct");
        
        // Step 10: Proceed to payment
        servicePage.clickPaymentButton();
        Assert.assertTrue(servicePopupPage.isLoaded(), "Popup should be loaded");
        servicePopupPage.closePopup();
        Assert.assertTrue(ecommercePaymentPage.isLoaded(), "Ecommerce payment page should be loaded");

        log.info("Whole flow test completed successfully");
    }

    @Test
    public void testWithDifferentScenarios() {
        // Load test data
        testData = new TestData(testDataManager);
        
        log.info("Testing with different scenarios using test data");
        
        // Test with valid user scenario
        TestData.TestUser validUser = testData.getUserForScenario("valid");
        log.info("Testing with valid user: {}", validUser);
        
        // Test with invalid user scenario
        TestData.TestUser invalidUser = testData.getUserForScenario("invalid");
        log.info("Testing with invalid user: {}", invalidUser);
        
        // Test with different search scenarios
        String validSearchTerm = testData.getSearchTermForScenario("valid");
        String invalidSearchTerm = testData.getSearchTermForScenario("invalid");
        
        log.info("Valid search term: {}, Invalid search term: {}", validSearchTerm, invalidSearchTerm);
        
        // Verify that we can access all test data
        Assert.assertNotNull(validUser.getPersonalNumber(), "Valid user personal number should not be null");
        Assert.assertNotNull(invalidUser.getPersonalNumber(), "Invalid user personal number should not be null");
        Assert.assertNotNull(testData.getBaseUrl(), "Base URL should not be null");
        Assert.assertNotNull(testData.getSearchResult(), "Search result should not be null");
        
        log.info("All test scenarios loaded successfully");
    }
}
