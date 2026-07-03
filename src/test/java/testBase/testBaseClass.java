package testBase;

import com.beust.jcommander.Parameter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.net.MalformedURLException;
import java.net.URL;

public class testBaseClass {
public static WebDriver driver;


@BeforeClass
@Parameters({"browser"})
    void setUp(String browser) throws MalformedURLException {

    if(browser.equalsIgnoreCase("chrome")){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");
        driver = new ChromeDriver(options);

    }

else if(browser.equalsIgnoreCase("edge")){
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");
        driver = new EdgeDriver(options);
    }
else{
    System.out.println("invalid browser");
    }

    driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");

    }
@AfterClass
void tearDown(){
    if(driver!=null){
        driver.quit();
    }
}

}