package Tests;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Synchronization {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "/Users/Lakshit/eclipse-workspace/SeleniumRevise/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//Implicit Wait declaration at the global level & it is implemented at every place where the element load is Happening
		//this is why it is defined at the Global level as below
		  
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		
		Thread.sleep(2000);
		driver.manage().window().maximize();
		System.out.println("Page Title is : "+ driver.getTitle());
		System.out.println("URL : "+ driver.getCurrentUrl());
		
		String[] itemsNeeded = {"Brocolli","Cucumber","Beetroot"};
		
		String CouponCode = "rahulshettyacademy"; 
		
		addiTems(driver,itemsNeeded,CouponCode);
		
		// either of the above statement line 27 or 31-32 can be used for calling the class
		// when we are using statement 27 , we are using the static keyword to access the main function of the class  directly,
		// and in 31-32 we are creating the object of the Synchronization class & accessing the function using that object.
		
		/*Synchronization sync = new Synchronization();
		sync.addiTems(driver, itemsNeeded);*/
		
		
		
		System.out.println("Automation Successfull !!");
		
		driver.close();
		
		
	}
	
	public static void addiTems(WebDriver driver, String[] itemsNeeded, String CouponCode)
	{
		List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
		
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
		
		//Explicit wait implementation , Generic way as always need to follow this step (line 89-90)
		WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(5));
		
		driver.findElement(By.cssSelector("img[alt='Cart']")).click();
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[placeholder='Enter promo code']")));
		driver.findElement(By.cssSelector("input[placeholder='Enter promo code']")).sendKeys(CouponCode);
		driver.findElement(By.xpath("//button[@Class='promoBtn']")).click();
		
		w.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("span.promoInfo")));
		
		Assert.assertEquals(driver.findElement(By.cssSelector("span.promoInfo")).getText(), "Code applied ..!");
		System.out.println(driver.findElement(By.cssSelector("span.promoInfo")).getText());
		
		
	}

}
