package testClasses;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AmazonPageLocatorsPractice {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id='twotabsearchtextbox']")
	WebElement searchTextBox;
	
	@FindBy(xpath="//*[@type='submit']")
	WebElement submitButton;
	
	@FindBy(xpath="//span[(text()='Brands')]/parent::*/following-sibling::ul/span/child::span[7]/\"\r\n"
			+ "					+ \"following-sibling::li/span/child::div/div/following-sibling::a/span[text()='See more']")
	WebElement seeMoreExpandIcon;
	
	@FindBy(xpath="//span[contains(text(),'Panasonic')]")
	WebElement panasonicTargetEle;
	
	AmazonPageLocatorsPractice(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@Test
	public void traverseTabs() throws InterruptedException {
		driver = new ChromeDriver();
		 
		
		 
		driver.get("https://www.amazon.in/");
		
		driver.manage().window().maximize();
		
	/*	WebElement continueButton= driver.findElement(By.xpath("//button[@type='submit']"));
		
		if(continueButton.isDisplayed()) {
			continueButton.click();
		}
		else {
		*/
		  
		//	WebElement searchTextBox = driver.findElement(By.xpath("//*[@id='twotabsearchtextbox']"));
			searchTextBox.sendKeys("mobiles");
			
			// Then enter search button button
		//	WebElement submitButton = driver.findElement(By.xpath("//*[@type='submit']"));
			submitButton.click();
			
			// Find 1st Expandable icon See More and click on it
			
			//Navigate to Brands section in left and click on see more expandable icon
			
		//	WebElement seeMoreExpandIcon = driver.findElement(By.xpath("//span[(text()='Brands')]/parent::*/following-sibling::ul/span/child::span[7]/"
		//			+ "following-sibling::li/span/child::div/div/following-sibling::a/span[text()='See more']"));
			
			seeMoreExpandIcon.click();
			
			System.out.println("Element is clicked");
			
	//		WebElement panasonicTargetEle = driver.findElement(By.xpath("//span[contains(text(),'Panasonic')]"));
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
			
			js.executeScript("arguments[0].scrollIntoView(true)", panasonicTargetEle);
			
			Assert.assertTrue(panasonicTargetEle.isDisplayed());
			
			panasonicTargetEle.click();
			
			System.out.println(" ");
			WebElement panasonicSearchTarget = driver.findElement(By.xpath("//span[contains(text(),'Panasonic KX-TS500B Integrated Corded Phone System, Black')]"));
			
			js.executeScript("arguments[0].scrollIntoView(true)", panasonicSearchTarget);
			
			Assert.assertTrue(panasonicSearchTarget.isDisplayed());
			
			Thread.sleep(5000);
			
			List<WebElement> add2Cart = driver.findElements(By.xpath("//button[@name='submit.addToCart']"));
			
			for (WebElement webElement : add2Cart) {
				if(panasonicSearchTarget.getText().equalsIgnoreCase("Panasonic KX-TS500B Integrated Corded Phone System, Black")) {
					webElement.click();
					System.out.println("Items has been added to cart");
					// Now validate 1 item added to the cart
					WebElement oneItem = driver.findElement(By.xpath("//div[@class='a-declarative']/span[contains(text(),'1')]"));
					Assert.assertEquals(oneItem.getText(), "1");
					break;
				}
			}
			
	//	}
		
		driver.close();
	}
}
