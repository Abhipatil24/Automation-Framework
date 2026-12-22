package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionUtils {
    public static Actions actions;

    public static void moveToElementActions(WebDriver driver, WebElement element){
        actions=new Actions(driver);
        actions.moveToElement(element).perform();

    }

public static void contextClickActions(WebDriver driver, WebElement element){
        actions=new Actions(driver);
       actions.contextClick(element).perform();

    }

public static void dragAndDropAction(WebDriver driver, WebElement srcElement, WebElement descElement){
        actions=new Actions(driver);
        actions.dragAndDrop(srcElement,descElement).perform();

    }
}
 