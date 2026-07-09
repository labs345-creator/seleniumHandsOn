package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class basePage {
     WebDriver driver;
     WebDriverWait myWait;
    public basePage(WebDriver driver){

        this.driver = driver;
        PageFactory.initElements(driver, this);
        myWait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }



}
