package Tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class updatedDropdowns {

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
		
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(2000);
		int i=1;
		while(i<5)
		{
		driver.findElement(By.id("hrefIncAdt")).click();
		i++;
		}
		
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		
		String Value = driver.findElement(By.id("divpaxinfo")).getText();
		
		if(Value == "5 Adult" )
		{
			System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		}
		
		driver.close();
	}

}
