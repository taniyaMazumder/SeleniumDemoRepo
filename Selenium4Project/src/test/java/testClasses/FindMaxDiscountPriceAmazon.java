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


public class FindMaxDiscountPriceAmazon {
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
		  
		  
		  // now get xpath for discount price
		   List<WebElement> discPriceList = driver.findElements(By.xpath("//span[contains(text(),'off')]"));
		  
		  // Now extract int from the list of string
		   System.out.println(discPriceList.size());
		   List<Integer> discountedPrice = new ArrayList<>();
		   
		   for(int i=0;i<discPriceList.size();i++) {
			  // System.out.println(discPriceList.get(i).getText());
			   String extractInt = extractedString(discPriceList.get(i).getText());
			   int intVal = Integer.parseInt(extractInt);
			   discountedPrice.add(intVal);
			   
		   }
		   System.out.println(discountedPrice);
		   // Now map between webelement and it's discounted price
		   Map<WebElement,Integer> map = new HashMap<>();
		   
		   for(int j=0;j<discPriceList.size();j++) {
			   map.put(discPriceList.get(j), discountedPrice.get(j));
		   }
		   
		   List<Entry<WebElement,Integer>> le = new ArrayList<Map.Entry<WebElement, Integer>>(map.entrySet());
		   
		   le.sort(Entry.comparingByValue());
		   
		   for(Entry e: le) {
			   System.out.println(e.getValue());
		   }
		   // Get the lowest discounted price web element and click
		   le.get(0).getKey().click();
		   System.out.print(le.get(0).getKey() +" : "+le.get(0).getValue());
		// Get the highest discounted price web element and click
	    	driver.switchTo().defaultContent();
	    	le.get(le.size()-1).getKey().click();
	    	System.out.print(le.get(le.size()-1).getKey() +" : "+le.get(le.size()-1).getValue());
		  
	}
	public static String extractedString(String s) {
		StringBuilder digit = new StringBuilder();
		
		for(char c: s.toCharArray()) {
			if(Character.isDigit(c)) {
				digit.append(c);
			}
		}
		return digit.toString();
	}
	
}
