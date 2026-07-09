package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class selectDropDownsPage extends  basePage {
    public selectDropDownsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//select[@id='country']") WebElement selDropDown;

    public String selectDropDown(String option){

        Select sel = new Select(selDropDown);

        sel.selectByVisibleText(option);

      String val =   sel.getFirstSelectedOption().getText();

        return val;


    }






}
