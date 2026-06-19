package Tests;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class windowHandles {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "/Users/Lakshit/eclipse-workspace/SeleniumRevise/msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[text()='Free Access to InterviewQues/ResumeAssistance/Material']")).click();
		
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it = windows.iterator();
		String parentid = it.next();
		String childid = it.next();
		driver.switchTo().window(childid);
		
		String email= driver.findElement(By.cssSelector(".im-para.red")).getText().split("at")[1].trim().split(" ")[0];
		
		System.out.println(email);
		
		driver.switchTo().window(parentid);
		
		driver.findElement(By.id("username")).sendKeys(email);
		
		String password = driver.findElement(By.cssSelector(".text-center.text-white")).getText().split("is")[2].trim();
		
		System.out.println(password);
		
		driver.findElement(By.id("password")).sendKeys(password);
		
		
		driver.quit();
		
		

	}

}
