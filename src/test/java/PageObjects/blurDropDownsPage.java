package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class blurDropDownsPage extends basePage{
    public blurDropDownsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath="//input[@name='username']") WebElement uName;
    @FindBy(xpath="//input[@name='password']") WebElement password;
    @FindBy(xpath="//button[@type='submit']") WebElement submit;
    @FindBy(xpath = "//span[text()='PIM']") WebElement pim;
    @FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[3]") WebElement jobTitle;
    @FindBy(xpath = "//div[@role='listbox']//div[@role='option']//span") List<WebElement> options;
    @FindBy(xpath = "//label[text()='Job Title']/parent::div/parent::div/child::div[2]/child::div/child::div/child::div[1]")
    WebElement selectedVal;

    public void login(String username, String pass){
        uName.sendKeys(username);
        password.sendKeys(pass);
        submit.click();
    }
public void clickPIM(){
        myWait.until(ExpectedConditions.elementToBeClickable(pim)).click();
       // pim.click();
}

public String selectJobTitle(String job){

    jobTitle.click();

for(WebElement e : options){
    String op = e.getText();

    if(op.equalsIgnoreCase(job)){
        e.click();
        break;
    }


}
    return selectedVal.getText();
}

}
