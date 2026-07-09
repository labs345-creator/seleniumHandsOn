package testBase;

import PageObjects.checkBoxesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class checkBoxTest extends testBaseClass{
@Test
    void validateCheckbox(){

        driver.get("https://testautomationpractice.blogspot.com/");

        checkBoxesPage chb = new checkBoxesPage(driver);

        boolean flag =chb.selectDays();

        Assert.assertTrue(flag);


    }
}
