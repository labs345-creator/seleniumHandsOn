package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class mouseHoverPage extends basePage{


    public mouseHoverPage(WebDriver driver) {
        super(driver);
    }


    @FindBy(css =  "#doubleBtn")
    WebElement dblClick;
    @FindBy(css = "#doubleStatus") WebElement doubleStatus;
    @FindBy(css = "#rightBtn") WebElement rightClick;
    @FindBy(css = "#rightStatus") WebElement rightStatus;
    @FindBy(css = "#tooltipTarget") WebElement hoverOn;
    @FindBy(css = "#tooltipStatus") WebElement hoverOnStatus;
    Actions act = new Actions(driver);

    public String doubleClick(){
        act.doubleClick(dblClick).perform();
return doubleStatus.getText();
    }

    public String rightClick(){

      act.contextClick(rightClick).perform();
     // myWait.until(ExpectedConditions.textToBePresentInElement(rightStatus, "Double Click Detected ✅"));
        return rightStatus.getText();

    }

    public String hover(){

       act.moveToElement(hoverOn).perform();
        return hoverOnStatus.getText();

    }









}
