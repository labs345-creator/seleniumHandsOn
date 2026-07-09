package testBase;

import PageObjects.homePage;
import org.testng.Assert;
import org.testng.annotations.Test;
import testBase.testBaseClass;

public class homePageTest extends testBaseClass {
   @Test
    void addProducts(){
       driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
        homePage hm = new homePage(driver);
        hm.addProductInCart("Cucumber - 1 Kg", 2);
        String status = hm.returnStatus();
System.out.println(status);

Assert.assertTrue(status.contains("ADDED"));
        // Validate that the product was successfully added to the cart
       // Assert.assertTrue(isProductAdded, "Product should be added to cart with '✔ ADDED' status");
    }



}