package testClasses;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownDemo {

	static WebDriver driver;
	
	public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver", "D:\\TANIYA\\Projects\\BasicSelenium4Project\\Selenium4Project\\src\\test\\resources\\drivers\\chromedriver.exe");
    	
    	driver = new ChromeDriver();
    	
    	driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
    	
    	driver.manage().window().maximize();
    	
    	WebElement dropdown = driver.findElement(By.xpath("//div[@rel-title='Select Country']/p/select"));
    	
    	Select select = new Select(dropdown);
    	
    	List<WebElement> options = select.getOptions();
    	
    	for(WebElement op: options) {
    		System.out.println(op.getText());
    	}
    	//select.selectByVisibleText("Western Sahara"); // using by option text visible in dom
    	select.selectByValue("SOM");// using by option value present in dom
	}

}
