package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class keyBoardActionsPage extends basePage{


    public keyBoardActionsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "#inputText1") WebElement input1;
    @FindBy(css = "#inputText2") WebElement input2;
    @FindBy(css="#compareButton") WebElement compare;
    @FindBy(css =  ".messageForUser") WebElement messageBox;

    Actions act = new  Actions(driver);
    public String compareTexts(String str){

        input1.sendKeys(str);

        act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
        act.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
        act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
        act.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();

        compare.click();
        // messageBox is a WebElement; visibilityOfElementLocated expects a By locator.
        // Use visibilityOf for WebElement instances instead of casting.
        myWait.until(ExpectedConditions.visibilityOf(messageBox));
        //System.out.println(messageBox.getText());
        return messageBox.getText();



    }















}
