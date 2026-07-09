package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class autosuggestPage extends basePage {


    public autosuggestPage(WebDriver driver) {
        super(driver);
    }


    @FindBy(xpath ="//textarea[@title='Search']") WebElement searchBox;
    @FindBy(xpath="//div[@role='presentation']//li//div/div[@role='presentation']/span[contains(text(), 'alpha')]") List<WebElement> options;

    public void searchBox(String str, String s){

        searchBox.sendKeys(str);
myWait.until(ExpectedConditions.visibilityOfAllElements(options));
        for(WebElement e : options){
            String text =  e.getText();
//System.out.println(e.getText());
            if(text.contains("box office")){
                System.out.println(text);
                e.click();
                break;
            }

        }


    }
}
