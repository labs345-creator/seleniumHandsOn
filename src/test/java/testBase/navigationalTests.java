package testBase;

import org.testng.annotations.Test;

public class navigationalTests extends testBaseClass  {
@Test
    void testNavigationalCommands(){

        driver.get("https://demo.nopcommerce.com/register?returnUrl=%2F");
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        driver.navigate().back();
        System.out.println(driver.getCurrentUrl());



        driver.navigate().forward();
        System.out.println(driver.getCurrentUrl());


    }

}
