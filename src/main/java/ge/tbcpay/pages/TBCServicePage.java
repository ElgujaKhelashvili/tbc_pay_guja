package ge.tbcpay.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class TBCServicePage extends BasePage {
    private static final Logger log = LoggerFactory.getLogger(TBCServicePage.class);

    @FindBy(id = "service_input")
    private WebElement personalNumberInput;

    @FindBy(id = "service_input_submit_button")
    private WebElement serviceInputSubmitButton;

    @FindBy(xpath = "//div[@class='input-container w-full']//div")
    private WebElement textElementMessage;

    @FindBy(xpath = "//img[@alt='logo']")
    private WebElement logo;

    @FindBy(xpath = "//div[@id='service_selector']//label[text()='აირჩიეთ სერვისი']")
    private WebElement serviceSelectorByText;

    @FindBy (id="TBCServiceName")
    private WebElement serviceName;

    @FindBy(xpath = "//div[@id='TBCServiceName']//a[contains(@title,'GE')]")
    private List<WebElement> serviceSelectorOptions;

    @FindBy(xpath= "//div[contains(@class,'relative flex w-full flex-col gap-6')]")
    private WebElement serviceContainerAfterSelectService;

    @FindBy(name = "1355")
    private WebElement amountInput;

    @FindBy(xpath = "//button[contains(., 'გადახდა')]")
    private WebElement paymentButton;


    public TBCServicePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);

    }

    public void writeInPersonalNumberField(String personalNumber) {
        waitForVisible(personalNumberInput);
        type(personalNumberInput, personalNumber);
    }

    public String getMessageText() {
        WebElement element = driver.findElement(By.xpath("//div[@class='input-container w-full']//div"));
        return element.getAttribute("class");
    }

    public void clickSubmitButton() {
        waitForVisible(serviceInputSubmitButton);
        serviceInputSubmitButton.click();
    }

    public void waitSelectorServiceToAppear() {
        waitForVisible(serviceSelectorByText);
    }

    public void selectService(String service) {
        click(serviceSelectorByText);
        waitForVisible(serviceName);
        clickItem(serviceSelectorOptions, service);
    }

    public void writeAmount(String amount) {
        waitForVisible(amountInput);
        type(amountInput, amount);
    }

    public void clickPaymentButton() {
        waitForVisible(paymentButton);
        click(paymentButton);
    }

    public double getCommissionAmount() {
        WebElement commissionElement = driver.findElement(
                By.xpath("//button[contains(@class, 'border-b border-dotted border-gray-500 font-bold text-gray-600')]//span[1]")
        );

        wait.until(d -> !commissionElement.getText().equals("0"));
        String numeric = commissionElement.getText().replaceAll("[^0-9]", "");
        double commission = Double.parseDouble(numeric);
        log.info("Updated commission: {}", commission);

        return Double.parseDouble(numeric);
    }

    public boolean checkIfCommissionsCorrect(double baseAmount, double commissionPercentage) {
        log.info("Checking commission amount: {} for base amount: {} and commission percentage: {}", getCommissionAmount(), baseAmount, commissionPercentage);
        return isPercentageCorrect(baseAmount,commissionPercentage, getCommissionAmount());
    }

    @Override
    public boolean isLoaded() {
        waitForVisible(logo);
        return logo.isDisplayed();
    }
}
