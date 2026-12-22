package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class ForgetPasswordPage {

    public ForgetPasswordPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}
