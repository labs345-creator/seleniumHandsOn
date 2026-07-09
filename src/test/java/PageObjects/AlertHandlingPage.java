package PageObjects;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AlertHandlingPage extends basePage {

    public AlertHandlingPage(WebDriver driver) {
        super(driver);
    }


    @FindBy(xpath="//button[text()='Click for JS Alert']") WebElement jsAlert;
    @FindBy(xpath="//button[text()='Click for JS Confirm']") WebElement jsConfirm;
    @FindBy(xpath="//button[text()='Click for JS Prompt']")
    WebElement jsPrompt;
    @FindBy(css = "#result") WebElement result;


    public String handleAlert(){

        jsAlert.click();
        Alert al = driver.switchTo().alert();
        String alertText = al.getText();
        al.accept();
        return alertText;

    }




    public String handleConfirmAlert(){

        jsConfirm.click();
        Alert confirm = driver.switchTo().alert();
        String alertText = confirm.getText();
        confirm.accept();
        return alertText;

    }


public  String handlePromptAlert(String val){

    jsPrompt.click();
    Alert al = driver.switchTo().alert();
    al.sendKeys(val);
    al.accept();
    String text = result.getText();

    return text;

}












}
