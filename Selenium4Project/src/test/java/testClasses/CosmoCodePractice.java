package testClasses;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CosmoCodePractice {
	
	
	WebDriver driver;
	
	@Test
	public void traverseTabs() {
		driver = new ChromeDriver();
		
		driver.get("https://cosmocode.io/automation-practice-webtable/");
		
		driver.manage().window().maximize();
		
		// List of country names where French and other languages are also primary language
		List<WebElement> listOfCountryNames = driver.findElements(By.xpath("//td[contains(text(),'French')]/preceding-sibling::td[3]"));
		
		System.out.println("Size of list: " +listOfCountryNames.size());
		
		for (WebElement webElement : listOfCountryNames) {
			System.out.println(webElement.getText());
			
		}
		// List of country names where only French is primary language
		System.out.println(" ");
		System.out.println("========================================");
		List<WebElement> listOfCountryNames2 = driver.findElements(By.xpath("//td[contains(text(),'French') and not(contains(text(),'French;')) and not(contains(text(),'; French'))]/preceding-sibling::td[3]"));
		
		System.out.println("Size of list: " +listOfCountryNames2.size());
		
		for (WebElement webElement : listOfCountryNames2) {
			System.out.println(webElement.getText());
			
			// select Niger country from the country list 
			if(webElement.getText().equalsIgnoreCase("Niger")) {
			
				System.out.println(" ");
				System.out.println("========================================");
				
				WebElement nigerElement = driver.findElement(By.xpath("//input[@class='hasVisited' and @type='checkbox']/parent::*/following-sibling::td/strong[contains(text(),'Niger')]"));
				
				// Now check whether the visited checkbox is checked or not
				if(!nigerElement.isSelected()) {
					nigerElement.click();
					System.out.println("Checkbox is checked now");
				} else {
					System.out.println("Checkbox already selected");
				}
				break;
			} 
			
		}
		
		
		driver.close();
	}

}
