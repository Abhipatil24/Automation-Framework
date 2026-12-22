package testcases;

import io.cucumber.java.After;
import io.cucumber.java.nl.Stel;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.HomePage;
import pages.LoginPage;
import pages.MyAccountPage;
import testbase.WebTestBase;
import utils.PropertyReader;

public class LoginTest extends WebTestBase {

   public LoginPage loginPage;
   public HomePage homePage;
   public MyAccountPage myAccountPage;

    @BeforeMethod
    public void setUp(){
        initialization();
        loginPage=new LoginPage(driver);
        homePage = new HomePage(driver);
        myAccountPage = new MyAccountPage(driver);

    }

    @Test
    public void verifyLoginWithValidCredential() throws InterruptedException {
        SoftAssert sf = new SoftAssert();

        homePage.clickAcceptAllCookies();
        homePage.clickOnUserLogo();
        homePage.CloseFirstAdd();
        loginPage.setLogin(PropertyReader.getPropertyValue("username"),PropertyReader.getPropertyValue("password"));
        Thread.sleep(3000);
        homePage.clickOnUserLogo();


        sf.assertEquals(myAccountPage.getTextOfMyAccountElement(),"MY PROFILE");
        sf.assertAll();
    }

   @After
    public void  tearDown(){
        driver.close();
    }

}
