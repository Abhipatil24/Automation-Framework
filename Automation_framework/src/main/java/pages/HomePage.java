package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class HomePage {

    public WebDriver driver;

    @FindBy(xpath = "(//li[@class='icon-menu'][2])")
    WebElement userLogo;

    @FindBy(id="onetrust-accept-btn-handler")
    WebElement acceptAllCookies;

    @FindBy(xpath = "//button[@title='Close']")
    WebElement closeAdd;

    public HomePage (WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickAcceptAllCookies(){
        WaitUtils.waitUntilElementToBeClick(acceptAllCookies, driver);
    }

    public void clickOnUserLogo(){
        WaitUtils.waitUntilElementToBeClick(userLogo, driver);


    }
    public void CloseFirstAdd(){
        WaitUtils.waitUntilElementToBeClick(closeAdd,driver);
    }
}
