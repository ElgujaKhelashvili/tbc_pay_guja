package ge.tbcpay.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ResultPage extends BasePage{

    @FindBy(xpath="//div[@class='search-result-item']")
    private List<WebElement> resultItems;

    @FindBy(xpath = "//div[@class='flex flex-col gap-px']//a")
    private List<WebElement> items;

    @FindBy(xpath="//h1[contains(text(),'შედეგი')]")
    private WebElement searchedTitle;

    public void openPage(String uri) {
        driver.get(uri);
    }
    public void clickOnItem(String text) {
        clickItem(items, text);
    }

    public ResultPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Override
    public boolean isLoaded() {
        waitForVisible(searchedTitle);
        return searchedTitle.isDisplayed();
    }

}


