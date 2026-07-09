package testBase;

import PageObjects.blurDropDownsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

class blurDropDownsTest extends testBaseClass{



    @Test
    void validateBlurDropDowns(){

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        blurDropDownsPage bd = new blurDropDownsPage(driver);

        bd.login(p.getProperty("username"), p.getProperty("Password"));

        bd.clickPIM();
        String jobTitle = "Chief Executive Officer";
      String selectedTitle =   bd.selectJobTitle(jobTitle);
        Assert.assertEquals(selectedTitle, "jobTitle");


    }


}