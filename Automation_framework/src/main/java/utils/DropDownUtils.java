package utils;

import customexception.InvalidDropdownSelection;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropDownUtils {
    public static Select select;

    public static void DropDownBy(WebElement element, String option,String value){
        select=new Select(element);
        if (option.equalsIgnoreCase("value")){

            select.selectByValue(value);
        }else if(option.equalsIgnoreCase("visible")){
            select.selectByVisibleText(value);
        }else{
            throw new InvalidDropdownSelection("plese select dropdown value either \"value\" or \"visible\"");

        }
    }

    public static void DropDownBy(WebElement element, int index){
        select=new Select(element);
        select.selectByIndex(index);
    }
}
