package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class introduction {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "/Users/Lakshit/eclipse-workspace/SeleniumRevise/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		/*System.setProperty("webdriver.gecko.driver", "/Users/Lakshit/eclipse-workspace/SeleniumRevise/geckodriver.exe");
		WebDriver driver = new FirefoxDriver();
		
		System.setProperty("webdriver.edge.driver", "/Users/Lakshit/eclipse-workspace/SeleniumRevise/msedgedriver.exe");
		WebDriver driver = new EdgeDriver();*/
		
		driver.get("https://rahulshettyacademy.com");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		System.out.println("Page Title is : "+ driver.getTitle());
		System.out.println("URL : "+ driver.getCurrentUrl());
		
		

		driver.close();
		
		

	}

}
