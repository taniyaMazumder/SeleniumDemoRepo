package testClasses;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleSVGElements {

	static WebDriver driver;
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\TANIYA\\Projects\\BasicSelenium4Project\\Selenium4Project\\src\\test\\resources\\drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		
		List<WebElement> listSVG= driver.findElements(By.xpath("//*[name()='svg']//*[local-name()='path']"));
		for (WebElement webElement : listSVG) {
			String text = null;
			text = webElement.getAttribute("d");
			System.out.println(text);
		}
		

	}

}
