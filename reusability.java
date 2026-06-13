package Library;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;


public class reusability {
public static void capturedScreenshot(WebDriver driver,String screenshotname) {
	
	try {
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("./Screenshots/Homepage.png"));
		System.out.println("captured screenshot");
	} catch (Exception e) {
		System.out.println(" exception while capturing screenshot");
		e.printStackTrace();
	} 
	
}
}

	
	

