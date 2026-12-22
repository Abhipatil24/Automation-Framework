package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;


import java.time.Duration;

import static testbase.WebTestBase.driver;

public class WaitUtils {
    public static int  PAGE_LOAD_TIMEOUT =20;
    public static int EXPLICIT_WAIT= 20;
    public static WebDriverWait wait;

    public static void waitUntilElementToBeClick(WebElement element, WebDriver driver){
        wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT));
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();

    }

    public void waitUntilElementToBeVisible(WebElement element){
        wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT));
        wait.until(ExpectedConditions.visibilityOf(element));

    }


}
