package ge.tbcpay.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ServicePopupPage  extends BasePage{

        @FindBy(xpath = "//div[contains(@class,'absolute') and contains(@class,'top-1/2')]")
        private WebElement popupContainer;

        @FindBy(id = "login_modal_close_button")
        private WebElement closeButton;

    public ServicePopupPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isPopupVisible() {
            return waitForVisible(popupContainer).isDisplayed();
        }

        public void closePopup() {
            click(closeButton);
        }


        @Override
        public boolean isLoaded() {
            return isPopupVisible();
        }
    }

