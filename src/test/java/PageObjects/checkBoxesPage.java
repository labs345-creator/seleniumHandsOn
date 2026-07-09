package PageObjects;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class checkBoxesPage extends basePage {

    public checkBoxesPage(WebDriver driver) {
        super(driver);
    }

    // Locate the checkbox input elements (not the labels)
    @FindBy(xpath = "//input[@class='form-check-input' and @type='checkbox']")
    List<WebElement> dayInputs;

    public boolean selectDays(){
        boolean flag = false;
        // Click first four checkboxes
        for(int i=0; i<4 && i<dayInputs.size(); i++){
            WebElement input = dayInputs.get(i);
            // click the input to toggle checkbox
            input.click();
        }

        // Find the checkbox corresponding to "Sunday" and return its selected state
        for(WebElement input : dayInputs){
            try{
                WebElement label = input.findElement(By.xpath("following-sibling::label"));
                if(label.getText().equalsIgnoreCase("Sunday")){
                    flag = input.isSelected();
                    break;
                }
            }catch(Exception e){
                // ignore and continue
            }
        }

        return flag;

    }

}




