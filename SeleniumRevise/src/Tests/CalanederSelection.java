package Tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class CalanederSelection {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver",
				"/Users/Lakshit/eclipse-workspace/SeleniumRevise/chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		/*
		 * System.setProperty("webdriver.gecko.driver",
		 * "/Users/Lakshit/eclipse-workspace/SeleniumRevise/geckodriver.exe"); WebDriver
		 * driver = new FirefoxDriver();
		 * 
		 * System.setProperty("webdriver.edge.driver",
		 * "/Users/Lakshit/eclipse-workspace/SeleniumRevise/msedgedriver.exe");
		 * WebDriver driver = new EdgeDriver();
		 */

		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		System.out.println("Page Title is : " + driver.getTitle());
		System.out.println("URL : " + driver.getCurrentUrl());

		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click(); // Selecting departure dropdown
																						// button
		driver.findElement(By.xpath("//a[@value='DEL']")).click(); // Selecting Departure City
		Thread.sleep(2000);
		// driver.findElement(By.id("ctl00_mainContent_ddl_destinationStation1_CTXT")).click();
		// //Selecting Arrival dropdown button
		// driver.findElement(By.xpath("(//a[@value='VNS'])[2]")).click(); // Selecting
		// Arrival City
		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='VNS']"))
				.click();

		driver.findElement(By.cssSelector(".ui-state-default.ui-state-active")).click(); // for current active date

		// System.out.println(driver.findElement(By.id("ctl00_mainContent_view_date2")).isEnabled());
		// // To date is enable/disable check before clicking the radio button

		driver.findElement(By.xpath("//input[@value='RoundTrip']")).click();

		// System.out.println(driver.findElement(By.id("ctl00_mainContent_view_date2")).isEnabled());
		// // To date is enable/disable check after clicking the radio button

		if (driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1")) {
			System.out.println("Enabled");
			Assert.assertTrue(true);
		} else {
			System.out.println("Disabled");
			Assert.assertTrue(false);
		}

		Thread.sleep(2000);
		System.out.println("Automation Success !!");

		driver.close();

	}

}
