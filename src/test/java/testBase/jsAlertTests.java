package testBase;


import PageObjects.AlertHandlingPage;
import org.testng.Assert;
import org.testng.annotations.Test;

class jsAlertTests extends testBaseClass{

/*@Test
    void openUrl(){
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
    }*/

    @Test
    void validateJSAlert(){
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        AlertHandlingPage alert = new AlertHandlingPage(driver);

        String text = alert.handleAlert();

        Assert.assertEquals(text, "I am a JS Alert");

    }
@Test
    void validateJSConfirm(){
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        AlertHandlingPage alert = new AlertHandlingPage(driver);

      String confirm =   alert.handleConfirmAlert();

      Assert.assertEquals(confirm, "I am a JS Confirm");


    }
    @Test
    void validateJSPrompt(){
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        AlertHandlingPage alert = new AlertHandlingPage(driver);

       String text =  alert.handlePromptAlert("hello world");

       Assert.assertTrue(text.contains("hello world"));



    }




}