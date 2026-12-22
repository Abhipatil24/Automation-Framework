package testbase;

import constant.Browser;
import customexception.InvalidBrowserSelection;
import net.bytebuddy.implementation.bytecode.Throw;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import utils.PropertyReader;
import utils.WaitUtils;

import java.time.Duration;

public class WebTestBase {
   public static WebDriver driver;

    public static void initialization(){
        String browserName = PropertyReader.getPropertyValue("browser");

        if (browserName.equalsIgnoreCase(Browser.CHROME.toString())){
            driver = new ChromeDriver();
        }else if (browserName.equalsIgnoreCase(Browser.EDGE.toString())){
            driver = new EdgeDriver();
        }else if(browserName.equalsIgnoreCase(Browser.FIREFOX.toString())){
            driver = new FirefoxDriver();
        }else {
            throw new InvalidBrowserSelection("please select the correct browser");

        }
        driver.manage().window().maximize();
        driver.get(PropertyReader.getPropertyValue("url"));
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(WaitUtils.PAGE_LOAD_TIMEOUT));


    }


}
