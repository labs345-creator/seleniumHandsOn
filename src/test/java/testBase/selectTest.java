package testBase;

import PageObjects.selectDropDownsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class selectTest extends testBaseClass{
    @Test
    void selectTests(){
    driver.get("https://testautomationpractice.blogspot.com/");
        selectDropDownsPage sd = new selectDropDownsPage(driver);

      String val =   sd.selectDropDown("Canada");

        Assert.assertEquals(val, "Canada");


    }




}
