package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;
import utils.WebElimentUtil;

public class MyAccountPage {

    public WebDriver driver;

    @FindBy(xpath = "//h2[normalize-space()='My Profile']")
    WebElement myProfileElement;

    public MyAccountPage(WebDriver driver) {
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }

    public String getTextOfMyAccountElement() throws InterruptedException {
        Thread.sleep(3000);
        return WebElimentUtil.getTextElement(myProfileElement);
    }
}
