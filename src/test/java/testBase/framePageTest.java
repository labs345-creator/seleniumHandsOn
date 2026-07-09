package testBase;

import PageObjects.framePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class framePageTest extends testBaseClass{

@Test
    void validateFrames(){
driver.get("https://ui.vision/demo/webtest/frames/");
        framePage fp = new framePage(driver);

      boolean flag=   fp.handleFrames();

        Assert.assertTrue(flag);

    }


}
