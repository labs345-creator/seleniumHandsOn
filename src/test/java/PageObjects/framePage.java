package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class framePage extends basePage{


    public framePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath="//frame[@src='frame_5.html']") WebElement frame5;
    @FindBy(xpath = "//input[@type='text']") WebElement inputBox;
    @FindBy(tagName = "a") WebElement link;
    @FindBy(xpath = "//a[@id='logo']//img") WebElement logo;

    public boolean handleFrames(){

        driver.switchTo().frame(frame5);
        inputBox.sendKeys("hello world");
        link.click();

        return logo.isDisplayed();

    }

}
