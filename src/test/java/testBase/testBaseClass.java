package testBase;

import com.beust.jcommander.Parameter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public class testBaseClass {
public WebDriver driver;
public Properties p;

@BeforeClass
@Parameters({"browser"})
    void setUp(String browser) throws IOException {

    if(browser.equalsIgnoreCase("chrome")){
        ChromeOptions options = new ChromeOptions();
    //    options.addArguments("--headless");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }

else if(browser.equalsIgnoreCase("edge")){
        EdgeOptions options = new EdgeOptions();
     //  options.addArguments("--headless");
        driver = new EdgeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
else{
    System.out.println("invalid browser");
    }
FileReader fr = new FileReader("C:\\Users\\HP\\Desktop\\MyE2EAzureProject\\config.properties");
p = new Properties();
p.load(fr);
  //  driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");

    }
@AfterClass
void tearDown(){
    if(driver!=null){
        driver.quit();
    }
}

}