package testClasses;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AmazonTest {
	WebDriver driver;
    AmazonHomePage amazonHomePage;
    
    @BeforeMethod
    public void setUp() {
    	
    	System.setProperty("webdriver.chrome.driver", "D:\\TANIYA\\Projects\\BasicSelenium4Project\\Selenium4Project\\src\\test\\resources\\drivers\\chromedriver.exe");
    	
    	driver = new ChromeDriver();
    	
    	driver.manage().window().maximize();
    	
    	amazonHomePage = new AmazonHomePage(driver);
    }
    @Test
    public void testAmazonSearch() {
    	amazonHomePage.navigateToHomePage("https://www.amazon.in/");
    	amazonHomePage.searchProduct("mobiles");
    }
   // @Test
    public void getMaxPrice() {
    	List<WebElement> spanElements = driver.findElements(By.tagName("span"));
		  
		  for(WebElement span : spanElements) {
			  String spanText = span.getText();
			  System.out.println("Mobile Names are: " +spanText);
		  }
    }
   
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
