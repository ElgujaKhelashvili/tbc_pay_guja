package ge.tbcpay.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EcommercePaymentPage extends BasePage {

    @FindBy(id = "merchant-logo")
    private WebElement merchantLogo;

    @FindBy(id = "popoverButton")
    private WebElement helpButton;

    @FindBy(id = "payment-details-amount")
    private WebElement paymentAmount;

    @FindBy(id = "cardname")
    private WebElement cardNameInput;

    @FindBy(id = "cardNumber")
    private WebElement cardNumberInput;

    @FindBy(id = "expmonth")
    private WebElement expMonthDropdown;

    @FindBy(id = "expyear")
    private WebElement expYearDropdown;

    @FindBy(id = "cardExpirationDateCustom")
    private WebElement customExpDateInput;

    @FindBy(id = "cvc2")
    private WebElement cvcInput;

    @FindBy(id = "payment-submit")
    private WebElement payButton;


    public EcommercePaymentPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Override
    public boolean isLoaded() {
        waitForVisible(merchantLogo);
        return merchantLogo.isDisplayed();
    }

    public String getPaymentAmount() {
        return waitForVisible(paymentAmount).getText();
    }


    public void submitPayment() {
        click(payButton);
    }
}
