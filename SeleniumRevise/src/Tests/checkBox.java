package Tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class checkBox {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "/Users/Lakshit/eclipse-workspace/SeleniumRevise/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		/*System.setProperty("webdriver.gecko.driver", "/Users/Lakshit/eclipse-workspace/SeleniumRevise/geckodriver.exe");
		WebDriver driver = new FirefoxDriver();
		
		System.setProperty("webdriver.edge.driver", "/Users/Lakshit/eclipse-workspace/SeleniumRevise/msedgedriver.exe");
		WebDriver driver = new EdgeDriver();*/
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		System.out.println("Page Title is : "+ driver.getTitle());
		System.out.println("URL : "+ driver.getCurrentUrl());
		
		Assert.assertFalse(driver.findElement(By.id("ctl00_mainContent_chk_SeniorCitizenDiscount")).isSelected());
		
		driver.findElement(By.id("ctl00_mainContent_chk_SeniorCitizenDiscount")).click();
		System.out.println("Is Checkbox Selected : " + driver.findElement(By.id("ctl00_mainContent_chk_SeniorCitizenDiscount")).isSelected());
		
		//count the number of checkboxed 
		//find the common locator , which is common to all the checkboxes
		System.out.println("Total Number of Checkboxes : "+ driver.findElements(By.cssSelector("input[type='checkbox']")).size());
		
		driver.close();
	}

}
