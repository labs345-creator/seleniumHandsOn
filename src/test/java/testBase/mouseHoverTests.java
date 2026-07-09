package testBase;

import PageObjects.mouseHoverPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class mouseHoverTests extends testBaseClass{

@Test
    void mouseHoverTests(){

driver.get("https://vinothqaacademy.com/mouse-event/");
        mouseHoverPage mp = new mouseHoverPage(driver);

       String doubleText =  mp.doubleClick();

        Assert.assertEquals(doubleText, "Double Click Detected ✅");

        String rightClickText = mp.rightClick();
        Assert.assertEquals(rightClickText, "Menu opened ✅");

        String hoverText = mp.hover();
        Assert.assertEquals(hoverText, "Tooltip Visible ✅");


    }

}
