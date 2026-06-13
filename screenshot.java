package com.screenshotcapture;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class screenshot {
 
 @Test
 public static void main(String[] args)throws IOException{
	 ChromeDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.manage().deleteAllCookies();
	 driver.get("https://www.google.com");
	 
	 
	 File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	 
	 FileUtils.copyFile(src, new File("./Screenshots/Homepage.png"));
	 driver.quit();
 }
}
