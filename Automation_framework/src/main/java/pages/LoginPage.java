package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;



public class LoginPage {
    public WebDriver driver;

    @FindBy(xpath = "//input[@data-id='inputUsername']")
    WebElement userNameTextbox;

    @FindBy(xpath = "//input[@data-id='inputPassword']")
    WebElement passwordTextBox;

    @FindBy(xpath = "//button[@class='login-button slds-button']")
    WebElement loginBtn;

    public LoginPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    public  void setLogin(String username, String password){
        WaitUtils.waitUntilElementToBeClick(userNameTextbox,driver);
        userNameTextbox.sendKeys(username);
        WaitUtils.waitUntilElementToBeClick(userNameTextbox,driver);
        passwordTextBox.sendKeys(password);
        WaitUtils.waitUntilElementToBeClick(loginBtn, driver);


    }
}
