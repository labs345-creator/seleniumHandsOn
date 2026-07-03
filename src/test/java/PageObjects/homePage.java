package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class homePage extends basePage {


    public homePage(WebDriver driver) {

        super(driver);
    }


    @FindBy(xpath = "//div[@class='products-wrapper']//div[@class='product']//h4")
    List<WebElement> productList;
    @FindBy(xpath = "//div[@class='products-wrapper']//div[@class='product']//button")
    List<WebElement> addToCartButton;
    @FindBy(xpath = "//div[@class='products-wrapper']//div[@class='product']//a[text()='+']")
    List<WebElement> incrementButton;
String newText = null;

    public void addProductInCart(String prodName, int quantity){
       // WebDriverWait myWait = new WebDriverWait(driver, Duration.ofSeconds(5));
       // boolean flag = false;
        for(WebElement prod : productList){
            String name = prod.getText();

            if(name.equalsIgnoreCase(prodName)){
                int index = productList.indexOf(prod);
                for(int i=0; i<quantity-1; i++){
                    incrementButton.get(index).click();
                }
                WebElement buttonToClick = addToCartButton.get(index);
             //   System.out.println("Button text before click: " + buttonToClick.getText());
                buttonToClick.click();
              //  System.out.println("Button text after click: " + buttonToClick.getText());
                newText = buttonToClick.getText();
                break; // Exit loop after finding and adding the product
            }
        }

    }

public String returnStatus(){
        return newText;

}


}
