package testBase;

import PageObjects.keyBoardActionsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class keyBoardPageTests extends testBaseClass{

@Test
    public void keyBoardTests(){
driver.get("https://text-compare.com/");
        keyBoardActionsPage key = new keyBoardActionsPage(driver);

String text = key.compareTexts("miles to go");

        Assert.assertEquals(text, "The two texts are identical!");

    }

}
