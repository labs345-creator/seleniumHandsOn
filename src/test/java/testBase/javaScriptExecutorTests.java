package testBase;

import PageObjects.javaScriptExecutorPage;
import org.testng.annotations.Test;

public class javaScriptExecutorTests extends testBaseClass{
@Test
    void handleJsExecutor(){
        driver.get("https://testautomationpractice.blogspot.com/");
        javaScriptExecutorPage js = new javaScriptExecutorPage(driver);

        js.fillInputBox("john");
        js.clickRadio();
        js.scrollIntoViewTest();
        js.scrollBelow();

    }


}
