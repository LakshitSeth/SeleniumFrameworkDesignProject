package Tests;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class eCommerceCart {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "/Users/Lakshit/eclipse-workspace/SeleniumRevise/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		
		Thread.sleep(2000);
		driver.manage().window().maximize();
		System.out.println("Page Title is : "+ driver.getTitle());
		System.out.println("URL : "+ driver.getCurrentUrl());
		
		List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
		
		String[] itemsNeeded = {"Brocolli","Cucumber","Beetroot"};
		 // Type conversion of arrays to lists
		
		for ( int i=0; i< products.size(); i++)
		{
			
			List itemsNeededList = Arrays.asList(itemsNeeded);
			
			String[] name = products.get(i).getText().split("-");
			String formattedName = name[0].trim();
			
			int j=0;
			if(itemsNeededList.contains(formattedName))
			{
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				
				j++;
				
				if(j== itemsNeeded.length)
					break;
				
			}
				
		}
		
		System.out.println("Automation Successfull !!");
		
		driver.close();
		
		
	}

}
