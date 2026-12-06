package Basetast;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.homepage;

public class base {
    public WebDriver driver;
    homepage homepage;

    @BeforeClass
    public void Setup(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        homepage =new homepage(driver);
    }

    @BeforeMethod
    public void Gohome(){
        driver.get("https://the-internet.herokuapp.com");
    }

    @AfterClass
    public void close(){
        driver.quit();
    }

}
