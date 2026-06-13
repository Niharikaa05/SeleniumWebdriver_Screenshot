package screenshotdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import Library.reusability;
public class screenshotdemoclass {
	 WebDriver driver;
		@Test
		public void Setup()  {
			driver = new ChromeDriver();
			driver.navigate().to("https://practicetestautomation.com/practice-test-login/");
			driver.manage().window().maximize();
			reusability.capturedScreenshot(driver, "A. Launch Application - TakeScreenShot");
			driver.findElement(By.id("username")).sendKeys("student");
			driver.findElement(By.id("password")).sendKeys("Password123");
		
			driver.findElement(By.xpath("//button[@id='submit']")).click();
			reusability.capturedScreenshot(driver, "B.Click Sign In Button - TakeScreenShot");
			
			driver.quit();
			
	}
}