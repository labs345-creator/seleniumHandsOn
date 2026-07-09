package PageObjects;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class javaScriptExecutorPage extends basePage{

    public javaScriptExecutorPage(WebDriver driver){
        super(driver);
    }

@FindBy(xpath = "//input[@id='name']") WebElement inputBox;
@FindBy(xpath = "//input[@id='female']") WebElement radioButton;
@FindBy(xpath = "//div[@class='widget HTML']//h2[text()='Upload Files']") WebElement scrollElement;
    JavascriptExecutor js = (JavascriptExecutor) driver ;

public void fillInputBox(String str){

    js.executeScript("arguments[0].setAttribute('value', arguments[1])", inputBox, str);
}
public void clickRadio(){

    js.executeScript("arguments[0].click()", radioButton);
}

public void scrollIntoViewTest(){

    js.executeScript("arguments[0].scrollIntoView()", scrollElement);
}

public void scrollBelow(){
    js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
}

}
