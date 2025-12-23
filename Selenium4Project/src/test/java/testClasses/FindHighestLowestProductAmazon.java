package testClasses;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindHighestLowestProductAmazon {

	static WebDriver driver;
	
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\TANIYA\\Projects\\BasicSelenium4Project\\Selenium4Project\\src\\test\\resources\\drivers\\chromedriver.exe");
    	
    	driver = new ChromeDriver();
    	
    	driver.get("https://www.amazon.in/");
    	
    	driver.manage().window().maximize();
    	
    	WebElement searchTextBox = driver.findElement(By.id("twotabsearchtextbox"));
    	searchTextBox.sendKeys("mobiles");
    	
    	WebElement submitButton=driver.findElement(By.xpath("//*[@type='submit']"));
    	submitButton.click();
    	
    	List<WebElement> priceElements = driver.findElements(By.cssSelector("[class='a-price-whole']"));
    	int max = Integer.MIN_VALUE;
    	int min = Integer.MAX_VALUE;
    	
    	// print max and min price only
    	/*
    	for(int i=0;i<priceElements.size();i++) {
    		String priceStr= priceElements.get(i).getText();
    		priceStr = priceStr.replaceAll(",", "");
    		System.out.println(priceStr);
    		// now convert string to int and find max and min price
    		
    		int intVal = Integer.parseInt(priceStr);
    		max = Math.max(max, intVal);
    		min = Math.min(min, intVal);
    		
    		
    	}
    	System.out.println("Highest price is: "+max);
		System.out.println("Lowest price is: "+min);
		*/
    	
    	// click in those web elements whose having maxPrice and minPrice
    	
    	Map<WebElement,Integer> map = new HashMap<>();
    	// map has been taken to mapping the webelements with the price
    	for(int i=0;i<priceElements.size();i++) {
    		if(priceElements.get(i).getText()!="") {
    			map.put(priceElements.get(i), Integer.parseInt(priceElements.get(i).getText().replaceAll(",", "")));
    		}
    	}
    	
    	List<Entry<WebElement,Integer>> le = new ArrayList<Map.Entry<WebElement,Integer>>(map.entrySet());
    	
    	le.sort(Entry.comparingByValue());
    	
    	for(Entry e: le) {
    		System.out.println(e.getValue());
    	}
    	// now click on the lowest priced product
    	le.get(0).getKey().click();
    	// now click on the highest priced product
    	driver.switchTo().defaultContent();
    	le.get(le.size()-1).getKey().click();
    	
    	
	}

}
