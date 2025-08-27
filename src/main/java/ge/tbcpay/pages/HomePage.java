package ge.tbcpay.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import java.util.List;

public class HomePage extends BasePage {

    @FindBy(css = "input.w-full.rounded-full.font-medium.text-blue-700")
    private WebElement searchInput;

    @FindBy(css = "button.flex.rounded-full.bg-white\\/90")
    private WebElement searchToggleButton;

    @FindBy(xpath = "//img[@alt='logo']")
    private WebElement logo;

    @FindBy(css = ".container.py-3")
    private List<WebElement> itemsContainer;

    @FindBy(xpath = "//input[@type='tel']")
    private WebElement inputNumber;

    @FindBy(id = "service_input_submit_button")
    private WebElement submitBtn;

    @FindBy(xpath = "//div[@class='input-container w-full']//div//p")
    private WebElement pText;

    @FindBy(xpath = "//button[@type='submit' and span[text()='ძიება']]")
    private WebElement searchButton;


    public void openPage(String uri) {
        driver.get(uri);
    }

    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }

    public void search(String input) {
        try {
            click(searchToggleButton);
            click(searchInput);
            type(searchInput, input);
            click(searchButton);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }


    @Override
    public boolean isLoaded() {
        waitForVisible(logo);
        return logo.isDisplayed();
    }
}
