package testClasses;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleShadowDomHandling {
	static WebDriver driver;
	
	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "D:\\TANIYA\\Projects\\BasicSelenium4Project\\Selenium4Project\\src\\test\\resources\\drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("chrome://settings/?search=downloads");
		JavascriptExecutor jse = (JavascriptExecutor)driver;
	    WebElement search =(WebElement) jse.executeScript("return document.querySelector(\"body > settings-ui\").shadowRoot.querySelector(\"#toolbar\").shadowRoot.querySelector(\"#search\").shadowRoot.querySelector(\"#searchInput\")");
	    search.clear();
	    search.sendKeys("downloads item");
	}

}
