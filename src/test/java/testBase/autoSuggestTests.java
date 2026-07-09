package testBase;

import PageObjects.autosuggestPage;
import org.testng.annotations.Test;

public class autoSuggestTests extends testBaseClass{

@Test
    void validateAutoSuggestDropDowns(){
driver.get("https://www.google.com/");
        autosuggestPage auto = new autosuggestPage(driver);
        auto.searchBox("alpha", "alpha box office");


    }

}
